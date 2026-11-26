package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.League;
import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.model.Team;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder
{
    public static List<Team> teams = null;
    public static List<Player> players = null;
    public static List<League> leagues = null;

    private final League nba = new League("NBA", "USA",
            "The premier professional basketball league in North America," +
                    " featuring 30 teams.");
    private final League euroLeague = new League("EuroLeague", "Europe",
            "A top-tier European professional basketball competition" +
                    " featuring elite clubs from multiple countries.");
    private final League liga_ACB = new League("Liga ACB", "Spain",
            "The highest professional basketball league in Spain," +
                    " known for its competitive teams and high level of play.");

    @PostConstruct
    void init()
    {
        leagues = new ArrayList<>();

        leagues.add(nba);
        leagues.add(euroLeague);
        leagues.add(liga_ACB);

        teams = new ArrayList<>();

        teams.add(new Team("Los Angeles Lakers",
                "Los Angeles, California",new ArrayList<>(), nba));
        teams.add(new Team("Golden State Warriors",
                "San Francisco, California",new ArrayList<>(),euroLeague));
        teams.add(new Team("Chicago Bulls",
                "Chicago, Illinois",new ArrayList<>(), liga_ACB));
        teams.add(new Team("Boston Celtics",
                "Boston, Massachusetts",new ArrayList<>(), euroLeague));
        teams.add(new Team("Miami Heat",
                "Miami, Florida",new ArrayList<>(), nba));

        players = new ArrayList<>();

        players.add(new Player("1","LeBron",
                "James","Small Forward",23));
        players.add(new Player("2","Stephen",
                "Curry","Point Guard",30));
        players.add(new Player("3","Luka",
                "Doncic","Point Guard",0));
        players.add(new Player("4","Jayson",
                "Tatum","Small Forward",0));
        players.add(new Player("5","Nikola",
                "Jokic","Center",15));
        players.add(new Player("6","Giannis",
                "Antetokounmpo","Power Forward",34));
        players.add(new Player("7","Kevin",
                "Durant","Power Forward ",7));
        players.add(new Player("8","Anthony",
                "Edwards","Shooting Guard",5));
        players.add(new Player("9","Devin",
                "Booker","Shooting Guard",1));
        players.add(new Player("10","Joel",
                "Embiid","Center",21));
    }
}
