package controleur;

import modele.Partie;
import modele.Joueur;
import vue.VueConsole;
import vue.VueGraphique;


/**
 * Classe ControlleurJeu pour gérer le déroulement de la partie.
 * gère la boucle du jeu et relie Partie et VueConsole.
 */
public class ControllerJeu {
    /**
     * partie : La partie en cours.
     */
    private Partie partie;
    /**
     * vueConsole : La vue console pour afficher l'état de la partie.
     */
    private VueConsole vueConsole;
    /**
     * joueur1 : Le premier joueur de la partie.
     */
    private Joueur joueur1;
    /**
     * joueur2 : Le deuxième joueur de la partie.
     */
    private Joueur joueur2;

    /**
     * Constructeur de la classe ControlleurJeu.
     * @param joueur1 Le premier joueur de la partie.
     * @param joueur2 Le deuxième joueur de la partie.
     */
    public ControllerJeu(Joueur joueur1, Joueur joueur2) {
        // Initialiser la partie avec les deux joueurs
        this.partie = new Partie(joueur1, joueur2);
        // Initialiser la vue console
        this.vueConsole = new VueConsole(partie);
        // Initialiser les joueurs
        this.joueur1 = joueur1;
        this.joueur2 = joueur2;

        partie.ajouterObservateur(vueConsole);
    }

    /**
     * Démarre la partie.
     * Joue les tours jusqu'à ce que la partie soit terminée.
     */
    public void lancerJeu() {
        System.out.println("Debut du jeu !");
        joueur1.initialiser();
        joueur2.initialiser();
        joueur1.setGrilleAdverse(joueur2.getGrille());
        joueur2.setGrilleAdverse(joueur1.getGrille());

        while (!partie.estTermine()) {
            System.out.println(">>> Nouveau tour !");
            joueur1.jouer();
            if(partie.estTermine()) {
                break;
            }
            joueur2.jouer();
            partie.jouerTour();
            vueConsole.mettreAJour();
        }
        System.out.println("Fin du jeu !");
    }

    /**
     * Lance le jeu en mode console.
     * Affiche l'état de la partie dans la console.
     */
    public void lancerJeuConsole() {
        vueConsole.mettreAJour(); // Affiche l’état initial
        lancerJeu(); // boucle classique
    }


    /**
     * Lance le jeu en mode graphique.
     * Affiche l'état de la partie dans une interface graphique.
     */
    public void lancerJeuGraphique() {
        VueGraphique vueGraphique = new VueGraphique(partie); // Vue graphique branchée en Observateur
        lancerJeu(); // même boucle, la vue graphique se mettra à jour automatiquement
    }

}