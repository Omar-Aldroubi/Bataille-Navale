package main;

import java.util.Scanner;
import controleur.ControllerJeu;
import modele.*;
import vue.VueConsole;
import vue.VueGraphique;

/**
 * Classe principale pour lancer le jeu de bataille navale.
 */
public class Main {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         Scanner nomJoueur = new Scanner(System.in);
        // Créer un scanner pour lire les entrées de l'utilisateur
        System.out.println("Bienvenue dans la Bataille Navale !");
        System.out.print("Choisissez le mode de jeu (1 = Console, 2 = Graphique) : ");
        int choix = sc.nextInt();

       
        System.out.println("Entrez le nom du joueur : ");
        String nom = nomJoueur.nextLine();
        //System.out.println("Hello World");
        // Créer les joueurs
        Humain joueur1 = new Humain(nom, 10);
        //System.out.println("Hello " + joueur1.getNom());
        Ordinateur joueur2 = new Ordinateur(10);

        joueur1.setGrilleAdverse(joueur2.getGrille());
        joueur2.setGrilleAdverse(joueur1.getGrille());
        
        
        joueur1.initialiser();
        joueur2.initialiser();

        // Créer le contrôleur de jeu
        ControllerJeu jeu = new ControllerJeu(joueur1, joueur2);

        // Lancer le jeu
        if (choix == 1) {
            System.out.println("Mode Console lancé !");
            jeu.lancerJeuConsole(); // méthode à ajouter si besoin
        } else if (choix == 2) {
            System.out.println("Mode Graphique lancé !");
            jeu.lancerJeuGraphique(); // méthode à ajouter
        } else {
            System.out.println("Choix invalide. Veuillez redémarrer le jeu.");
        }
    }
}