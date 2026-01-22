package model.matchSettings;

public class Match {
    private Format format; 
    private Team team1;
    private Team team2;
    private ScoreRules scoreRules;
    
    public Match(Format format, Team team1, Team team2, ScoreRules socreRules) {
        this.format = format;
        this.team1 = team1;
        this.team2 = team2;
        this.scoreRules = scoreRules;
    }
}
