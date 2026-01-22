package model.matchSettings;

public class ScoreRules {
    private int maxOfSets;
    private int[] minOfGamesToWinTheSet;
    private int[] startOfTieBreak;
    private int[] minOfPointsOnTieBreak;
    private boolean[] advantageOnDeuce;
    
    public ScoreRules(int maxOfSets) {
        this.maxOfSets = maxOfSets;
    }
}
