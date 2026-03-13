package modele;

/**
 * Classe Partie pour gerer le déroulement d'une partie de jeu.
 */
public class Partie extends ModeleObservable{
    /**
     * joueur1 : Le premier joueur de la partie.
     */
    private Joueur joueur1;
    /**
     * joueur2 : Le deuxième joueur de la partie.
     */
    private Joueur joueur2;
    /**
     * joueurCourant : Le joueur dont c'est le tour de jouer.
     */
    private Joueur joueurCourant;

    /**
     * Constructeur de la classe Partie.
     * @param joueur1 Le premier joueur de la partie.
     * @param joueur2 Le deuxième joueur de la partie.
     */
    public Partie(Joueur joueur1, Joueur joueur2) {
        this.joueur1 = joueur1;
        this.joueur2 = joueur2;
        this.joueurCourant = joueur1; // Le premier joueur commence
    }

    /**
     * Permet de jouer un tour de la partie.
     * Le joueur courant tire sur le joueur adverse.
     * Le résultat du tir est affiché.
     * 
     */

    public void jouerTour() {
        if (!estTermine()) {
            joueur1.jouer();
            if (!estTermine()) {
                joueur2.jouer();
            }
        }
    }
    /*public void jouerTour() {
        // tableau de tirage 
        int[] tir = joueurCourant.jouer();
        Joueur adversaire = (joueurCourant == joueur1) ? joueur2 : joueur1;

        // touche : true si le tir touche un bateau adverse, false sinon
        boolean touche = adversaire.recevoirTir(tir[0], tir[1]);        
        System.out.println(joueurCourant.getNom() + " tire sur (" + tir[0] + ", " + tir[1] + ") : " + (touche ? "TOUCHE !" : "Manqué."));

        if(adversaire.aPerdu()) {
            System.out.println(joueurCourant.getNom() + " a gagné !");
        }

        // Changer de joueur
        joueurCourant = adversaire;

        // Notifier les vues que la grille a changé
        System.out.println(">>> Notifier les observateurs");
        notifierObservateurs();
    }*/

    /**
     * Vérifie si la partie est terminée.
     * @return true si la partie est terminée, false sinon.
     */
    public boolean estTermine() {
        boolean termine =  joueur1.aPerdu() || joueur2.aPerdu();
        System.out.println(">>> Vérification si la partie est terminée : " + termine);
        return termine;
    }

    /**
     * Retourne le joueur 1 de la partie.
     * @return Le joueur 1 de la partie.
     */
    public Joueur getJoueur1() {
        return this.joueur1;
    }

    /**
     * Retourne le joueur 2 de la partie.
     * @return Le joueur 2 de la partie.
     */
    public Joueur getJoueur2() {
        return this.joueur2;
    }

    /**
     * Retourne le joueur courant de la partie.
     * @return Le joueur courant de la partie.
     */
    public Joueur getJoueurCourant() {
        return this.joueurCourant;
    }

    
    public void tirHumain(int x, int y) {
        boolean touche = joueur2.recevoirTir(x, y);
        System.out.println("Vous avez " + (touche ? "touché !" : "raté.") + " en (" + x + ", " + y + ")");
        notifierObservateurs();

        if (estTermine()) {
            System.out.println("Partie terminée ! Vous avez gagné !");
            return;
        }

        // L’ordinateur joue
        joueur2.jouer();

        notifierObservateurs();

        if (estTermine()) {
            System.out.println("Partie terminée ! L’ordinateur a gagné !");
        }
        }

}