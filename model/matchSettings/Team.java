package model.matchSettings;

public class Team {
    private Player player1;
    private Player player2;
    private Score score;
    
    public Team(Player player) {
        player1 = player;
    }
    
    public Team(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }
}
