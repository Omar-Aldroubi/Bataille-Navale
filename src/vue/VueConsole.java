package vue;

import modele.Partie;
import modele.Observateur;
import modele.Grille;
import modele.Case;

/**
 * Classe VueConsole pour afficher l'état de la partie dans la console.
 * Elle implémente l'interface Observateur pour recevoir les notifications de changement d'état.
 */
public class VueConsole implements Observateur {
    /**
     * partie : La partie en cours.
     */
    private Partie partie;

    /**
     * Constructeur de la classe VueConsole.
     * @param partie La partie à observer.
     */
    public VueConsole(Partie partie) {
        this.partie = partie;
        // S'abonner à la partie pour recevoir les notifications de changement d'état
        partie.ajouterObservateur(this);
    }


    /**
     * affiche l'état actuel de la grille dans la console.
     */
    public void afficherGrille(Grille grille) {
        int taille = 10;

        //System.out.println("  A B C D E F G H I J");
        for (int i = 0; i < taille; i++) {
        for (int j = 0; j < taille; j++) {
            //Case.EtatCase etat = cases[i][j].getEtat();
            Case.EtatCase etat = grille.getCase(i, j).getEtat();
            if (grille.getCase(i, j).contientBateau() && etat == Case.EtatCase.INTACTE) {
                System.out.print(". "); // On ne montre pas les bateaux cachés
            } else if (etat == Case.EtatCase.TOUCHE) {
                System.out.print("X "); // Case touchée
            } else if (etat == Case.EtatCase.MANQUE) {
                System.out.print("o "); // Tir manqué
            } else {
                System.out.print(". "); // Eau intacte
            }
        }
        System.out.println();
    }
    }


    /**
     * mettre à jour l'affichage de la grille lorsque la partie change.
     * 
     */
    @Override
    public void mettreAJour() {
        System.out.println("\nMise à jour de la grille");
        afficherGrille(partie.getJoueur2().getGrille());
    }
}