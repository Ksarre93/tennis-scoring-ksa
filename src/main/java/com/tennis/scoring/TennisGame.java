package com.tennis.scoring;

/**
 * Gère la logique d'un jeu de tennis.
 */
public class TennisGame {
    private final Player playerA;
    private final Player playerB;
    private boolean gameOver;
    private Player winner;

    public TennisGame() {
        this.playerA = new Player("Player A");
        this.playerB = new Player("Player B");
        this.gameOver = false;
        this.winner = null;
    }

    /**
     * @throws IllegalArgumentException
     * @throws IllegalStateException
     * @param playerChar 'A' pour le joueur A, 'B' pour le joueur B
     */
    public void scorePoint(char playerChar) {
        if (gameOver) {
            throw new IllegalStateException("Le match est déjà terminé !");
        }

        Player scoringPlayer = getPlayerByChar(playerChar);
        Player otherPlayer = getOtherPlayer(scoringPlayer);

        // Si on est à égalité (deuce)
        if (isDeuce()) {
            handleDeuceScoring(scoringPlayer, otherPlayer);
        } else if (hasAdvantage(scoringPlayer)) {
            // Il avait déjà l'avantage, il gagne !
            winGame(scoringPlayer);
        } else if (hasAdvantage(otherPlayer)) {
            // L'autre avait l'avantage, retour à égalité
            resetToDeuce();
        } else if (scoringPlayer.getScore() == TennisScore.FORTY) {
            // Il était à 40, soit il gagne soit c'est égalité
            if (otherPlayer.getScore() == TennisScore.FORTY) {
                setDeuce();
            } else {
                winGame(scoringPlayer);
            }
        } else {
            // Score normal, on fait progresser
            scoringPlayer.advanceScore();
            // Vérification au cas où on arrive à 40-40
            if (scoringPlayer.getScore() == TennisScore.FORTY && otherPlayer.getScore() == TennisScore.FORTY) {
                setDeuce();
            }
        }
    }

    /**
     * Affiche le score actuel sous forme de chaîne formatée.
     */
    public String getCurrentScore() {
        if (gameOver) {
            return winner.getName() + " wins the game";
        }

        if (isDeuce()) {
            return "Deuce";
        }

        if (hasAdvantage(playerA)) {
            return "Advantage " + playerA.getName();
        }

        if (hasAdvantage(playerB)) {
            return "Advantage " + playerB.getName();
        }

        return String.format("%s : %s / %s : %s",
                playerA.getName(), playerA.getScore().getDisplayValue(),
                playerB.getName(), playerB.getScore().getDisplayValue());
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getWinner() {
        return winner;
    }

    public Player getPlayerA() {
        return playerA;
    }

    public Player getPlayerB() {
        return playerB;
    }

    
    private Player getPlayerByChar(char playerChar) {
        switch (playerChar) {
            case 'A':
                return playerA;
            case 'B':
                return playerB;
            default:
                throw new IllegalArgumentException("Caractère invalide : " + playerChar + " (utilise 'A' ou 'B')");
        }
    }

    private Player getOtherPlayer(Player player) {
        return player == playerA ? playerB : playerA;
    }

    private boolean isDeuce() {
        return playerA.getScore() == TennisScore.DEUCE && playerB.getScore() == TennisScore.DEUCE;
    }

    private boolean hasAdvantage(Player player) {
        return player.getScore() == TennisScore.ADVANTAGE;
    }

    // Quand quelqu'un marque depuis l'égalité, il prend l'avantage
    private void handleDeuceScoring(Player scoringPlayer, Player otherPlayer) {
        scoringPlayer.setScore(TennisScore.ADVANTAGE);
        otherPlayer.setScore(TennisScore.FORTY);
    }

    private void setDeuce() {
        playerA.setScore(TennisScore.DEUCE);
        playerB.setScore(TennisScore.DEUCE);
    }

    private void resetToDeuce() {
        setDeuce();
    }

    private void winGame(Player player) {
        this.winner = player;
        this.gameOver = true;
    }
}
