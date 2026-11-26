package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.service.LeagueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/leagues")
public class LeaguesController
{
    private final LeagueService leagueService;

    public LeaguesController(LeagueService leagueService)
    {
        this.leagueService = leagueService;
    }

    @GetMapping
    public String getLeaugesPage(Model model)
    {
        model.addAttribute("leagues",leagueService.listLeagues());

        return "listLeagues.html";
    }

}
