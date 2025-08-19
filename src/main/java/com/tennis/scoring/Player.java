package com.tennis.scoring;

/**
 * Représente un joueur de tennis avec son score actuel.
 */
public class Player {
    private final String name;
    private TennisScore score;

    public Player(String name) {
        this.name = name;
        this.score = TennisScore.LOVE; // Tout le monde commence à 0
    }

    public String getName() {
        return name;
    }

    public TennisScore getScore() {
        return score;
    }

    public void setScore(TennisScore score) {
        this.score = score;
    }

    /**
     * Fait progresser le score normalement jusqu'à 40.
     * Pour l'égalité et l'avantage, c'est géré dans TennisGame.
     */
    public void advanceScore() {
        switch (score) {
            case LOVE:
                score = TennisScore.FIFTEEN;
                break;
            case FIFTEEN:
                score = TennisScore.THIRTY;
                break;
            case THIRTY:
                score = TennisScore.FORTY;
                break;
            default:
                // À partir de 40 -> TennisGame s'en occupe
                break;
        }
    }

    /**
     * Remet le score à zéro (utile pour les tests).
     */
    public void resetScore() {
        this.score = TennisScore.LOVE;
    }
}
