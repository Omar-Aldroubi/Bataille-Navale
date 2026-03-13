package modele;

import java.util.Random;

/**
 * Classe Ordinateur représentant un joueur ordinateur héritant de la classe Joueur
 */
public class Ordinateur extends Joueur {

    /**
     * genérateur de nombres aléatoires
     */
    private Random random;

    /**
     * tableau de cases déjà tirées
     */
    private boolean[][] casesTirees;

    /**
     * Constructeur de la classe Ordinateur
     * @param tailleGrille taille de la grille
     */
    public Ordinateur(int tailleGrille) {
        super("Ordinateur", tailleGrille);
        this.random = new Random();
        this.casesTirees = new boolean[tailleGrille][tailleGrille];
    }

    /**
     * Méthode pour jouer
     * Tire sur une case aléatoire de la grille
     * @return un tableau d'entiers contenant les coordonnées (x, y) de la case tirée
     */
    @Override
    public void jouer() {
        System.out.println(nom + " joue...");
    
        Random random = new Random();
        int x, y;
        
        do {
            x = random.nextInt(grilleAdverse.getTaille());
            y = random.nextInt(grilleAdverse.getTaille());
        } while (grilleAdverse.getCase(x, y).getEtat() != Case.EtatCase.INTACTE); // Vérifie qu'on ne tire pas deux fois au même endroit

        boolean touche = grilleAdverse.tirer(x, y);

        if (touche) {
            System.out.println(nom + " a touché un bateau en (" + x + ", " + y + ") !");
        } else {
            System.out.println(nom + " a manqué son tir en (" + x + ", " + y + ")...");
        }
    }


}