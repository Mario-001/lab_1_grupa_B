package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Controller
@RequestMapping("/teamDetails")
public class TeamDetailsController
{
    private final TeamService teamService;

    public TeamDetailsController(TeamService teamService)
    {
        this.teamService = teamService;
    }

    @GetMapping
    public String getTeamDetailsPage(@RequestParam(required = false) Long teamId, Model model)
    {
        if( teamId == null )
        {
            return "redirect:/teams";
        }

        Team team = teamService.findById(teamId);
        model.addAttribute("team", team);

        return "teamDetails.html";
    }

    @PostMapping
    public String addPlayerToTeam(@RequestParam Long teamId,
                                  @RequestParam(required = false) String playerId)
    {
        try
        {
            teamService.addPlayerToTeam(teamId,playerId);
        }
        catch ( IllegalArgumentException e )
        {
            String ex = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);;

            return "redirect:/players?teamId="+ teamId +"&errorMessage=" + ex;
        }

        return "redirect:/teamDetails?teamId=" + teamId;
    }
}
