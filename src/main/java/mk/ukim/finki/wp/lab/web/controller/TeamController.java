package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.League;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.service.LeagueService;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Controller
@RequestMapping("/teams")
public class TeamController
{
    private final TeamService teamService;
    private final LeagueService leagueService;

    public TeamController(TeamService teamService, LeagueService leagueService)
    {
        this.teamService = teamService;
        this.leagueService = leagueService;
    }

    @GetMapping
    public String getTeamsPage(@RequestParam(required = false) String errorMessage,
                               Model model)
    {
        if( errorMessage != null && !errorMessage.isEmpty())
        {
            model.addAttribute("errorMessage",errorMessage);
        }

        List<Team> allTeams = teamService.listTeams();
        model.addAttribute("teams",allTeams);

        return "listTeams.html";
    }

    @GetMapping("/team-form/{teamId}")
    public String getEditTeamForm(@PathVariable Long teamId, Model model)
    {

        try
        {
            model.addAttribute("team", teamService.findById(teamId));
            model.addAttribute("leagues", leagueService.listLeagues());
        }
        catch ( IllegalArgumentException ex )
        {
            return "redirect:/teams?errorMessage=TeamNotFound";
        }

        return "team-form.html";
    }

    @GetMapping("/team-form")
    public String getAddTeamPage(Model model)
    {
        model.addAttribute("leagues", leagueService.listLeagues());

        return "team-form.html";

    }

    @PostMapping("/add")
    public String saveTeam(@RequestParam String name,
                           @RequestParam String city,
                           @RequestParam Long leagueId)
    {

        try
        {
            teamService.create(name,city,leagueId);
        }
        catch (IllegalArgumentException e)
        {
            String ex = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);

            return "redirect:/teams?errorMessage=" + ex;
        }


        return "redirect:/teams";
    }

    @PostMapping("/edit/{teamId}")
    public String editTeam(@PathVariable Long teamId,
                           @RequestParam String name,
                           @RequestParam String city,
                           @RequestParam Long leagueId)
    {
        try
        {
            teamService.update(teamId,name,city,leagueId);
        }
        catch ( IllegalArgumentException e )
        {
            String ex = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);

            return "redirect:/teams?errorMessage=" + ex;
        }

        return "redirect:/teams";
    }

    @PostMapping("/deleteByLeague/{leagueId}")
    public String deleteTeamByLeague(@PathVariable Long leagueId)
    {
        teamService.deleteByLeagueId(leagueId);
        leagueService.deleteById(leagueId);

        return "redirect:/leagues";
    }

    @PostMapping("/delete/{id}")
    public String deleteTeam(@PathVariable Long id)
    {
        teamService.deleteById(id);

        return "redirect:/teams";
    }
}
