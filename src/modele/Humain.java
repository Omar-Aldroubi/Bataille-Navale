package modele;

import java.util.Scanner;

/**
 * Classe Humain représentant un joueur humain heritant de la classe Joueur
 */
public class Humain extends Joueur {
    /**
     * Scanner pour lire les entrées de l'utilisateur
     */
    private Scanner scanner;

    /**
     * Constructeur de la classe Humain
     * @param nom nom du joueur
     * @param tailleGrille taille de la grille
     */
    public Humain(String nom, int tailleGrille) {
        super(nom, tailleGrille);
        this.scanner = new Scanner(System.in);
    }

    /**
     * Méthode pour jouer
     * Demande à l'utilisateur de saisir les coordonnées de la case à tirer
     * @return un tableau d'entiers contenant les coordonnées (x, y)
     */
    @Override
    public void jouer() {
        System.out.println(nom + " joue...");
    
        Scanner scanner = new Scanner(System.in);
        int x, y;

        do {
            System.out.print("Entrez la coordonnée X du tir : ");
            System.out.flush();
            x = scanner.nextInt();
            System.out.print("Entrez la coordonnée Y du tir : ");
            System.out.flush();
            y = scanner.nextInt();
        } while (x < 0 || x >= grilleAdverse.getTaille() || y < 0 || y >= grilleAdverse.getTaille() 
                || grilleAdverse.getCase(x, y).getEtat() != Case.EtatCase.INTACTE);

        boolean touche = grilleAdverse.tirer(x, y);

        if (touche) {
            System.out.println(nom + " a touché un bateau en (" + x + ", " + y + ") !");
        } else {
            System.out.println(nom + " a manqué son tir en (" + x + ", " + y + ")...");
        }
    }
}