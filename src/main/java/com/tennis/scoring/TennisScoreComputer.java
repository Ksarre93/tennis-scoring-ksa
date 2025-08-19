package com.tennis.scoring;

/**
 * Classe principale pour simuler un jeu de tennis.
 * Lit une séquence de points et affiche le score au fur et à mesure.
 */
public class TennisScoreComputer {

    /**
     * Traite une séquence de points et affiche le score après chaque point.
     * 'A' = point pour le joueur A, 'B' = point pour le joueur B
     */
    public static void computeAndDisplayScores(String pointSequence) {
        if (pointSequence == null) {
            throw new IllegalArgumentException("La séquence ne peut pas être null");
        }

        TennisGame game = new TennisGame();
        
        // On parcourt chaque caractère de la séquence
        for (int i = 0; i < pointSequence.length(); i++) {
            char point = pointSequence.charAt(i);
            
            // Vérification des caractères valides
            if (point != 'A' && point != 'B') {
                throw new IllegalArgumentException(
                    String.format("Caractère invalide '%c' à la position %d. Utilise seulement 'A' ou 'B'.", 
                                point, i));
            }
            
            // Si le jeu est terminé, on arrête
            if (game.isGameOver()) {
                break;
            }
            
            // On marque le point et on affiche le score
            game.scorePoint(point);
            System.out.println(game.getCurrentScore());
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Exemple: java TennisScoreComputer ABABAA");
            return;
        }

        try {
            computeAndDisplayScores(args[0]);
        } catch (Exception e) {
            System.err.println("Erreur: " + e.getMessage());
        }
    }
}
