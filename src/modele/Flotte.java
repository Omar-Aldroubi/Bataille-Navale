package modele;
import java.util.Random;

/**
 * Classe Flotte représentant une flotte de bateaux
 */
public class Flotte {
    /**
     * tableau de bateaux
     */
    private Bateau[] bateaux;
    /**
     * tableau de taille des bateaux
     */
    private static final int[] TAILLES = {2, 3, 3, 4, 5};

    /**
     * Constructeur de la flotte
     * @param grille la grille sur laquelle placer les bateaux
     */
    public Flotte(Grille grille) {
        // Initialiser le tableau de bateaux
        bateaux = new Bateau[5];
        placerBateaux(grille);
    }


    /**
     * Place les bateaux sur la grille
     * @param grille la grille sur laquelle placer les bateaux
     */
    public void placerBateaux(Grille grille) {
        Random rand = new Random();
        // Placer les bateaux de manière aléatoire
        for (int i = 0; i < bateaux.length; i++) {
            boolean place = false;
            while (!place) {
                int x = rand.nextInt(grille.getTaille());
                int y = rand.nextInt(grille.getTaille());
                boolean horizontal = rand.nextBoolean();
                // Vérifier si le bateau peut être placé
                if (peutPlacerBateau(grille, x, y, TAILLES[i], horizontal)) {
                    bateaux[i] = new Bateau();
                    for (int j = 0; j < TAILLES[i]; j++) {
                        int newX = horizontal ? x + j : x;
                        int newY = horizontal ? y : y + j;
                        bateaux[i].ajouterPosition(newX, newY);
                        grille.placerBateau(newX, newY);
                    }
                    place = true;
                }
            }
        }
    }


    /**
     * Vérifie si un bateau peut être placé à la position (x, y) sur la grille
     * @param grille la grille sur laquelle placer le bateau
     * @param x coordonnée x de la case
     * @param y coordonnée y de la case
     * @param taille taille du bateau
     * @param horizontal true si le bateau est placé horizontalement, false sinon
     * @return true si le bateau peut être placé, false sinon
     */
    private boolean peutPlacerBateau(Grille grille, int x, int y, int taille, boolean horizontal) {
        for (int i = 0; i < taille; i++) {
            int newX = horizontal ? x + i : x;
            int newY = horizontal ? y : y + i;

            if (newX >= grille.getTaille() || newY >= grille.getTaille() || grille.getAffichageCase(newX, newY) != '.') {
                return false;
            }
        }
        return true;
    }

    /**
     * Retourne le tableau de bateaux
     * @return le tableau de bateaux
     */
    public Bateau[] getBateaux() {
        return bateaux;
    }
}