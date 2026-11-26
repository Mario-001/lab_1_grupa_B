package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.service.PlayerService;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/players")
public class PlayerController
{
    private final PlayerService playerService;
    private final TeamService teamService;

    public PlayerController(PlayerService playerService, TeamService teamService)
    {
        this.playerService = playerService;
        this.teamService = teamService;
    }

    @GetMapping
    public String getPlayersPage(@RequestParam(required = false) Long teamId,
                                 @RequestParam(required = false) String errorMessage,
                                 Model model)
    {

        if(errorMessage != null && !errorMessage.isEmpty())
        {
            model.addAttribute("errorMessage", errorMessage);
        }

        if( teamId == null )
        {
            return "redirect:/teams?errorMessage=Please select a team";
        }

        try
        {
            Team team = teamService.findById(teamId);

            model.addAttribute("team", team);
            model.addAttribute("players", playerService.listPlayers());
        }
        catch ( IllegalArgumentException ex )
        {
            return "redirect:/teams";
        }

        return "playersList.html";

    }
}
