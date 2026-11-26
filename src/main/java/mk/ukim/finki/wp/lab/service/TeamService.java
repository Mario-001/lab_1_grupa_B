package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.League;
import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.model.Team;

import java.util.List;

public interface TeamService
{
    List<Team> listTeams();
    Team findById(Long id);
    Team addPlayerToTeam(Long teamId, String playerId);
    void deleteById( Long id );
    Team create(String name, String city, Long leagueId);
    Team update(Long id, String name, String city, Long leagueId);
    void deleteByLeagueId( Long id );

}
