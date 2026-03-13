package modele;

public abstract class Joueur {
    protected Grille grille;
    protected String nom;
    private Flotte flotte;
    protected Grille grilleAdverse;
    public Joueur(String nom, int tailleGrille) {
        this.nom = nom;
        this.grille = new Grille(tailleGrille);
        System.out.println(">> Etat initial de la grille :");
        this.flotte = new Flotte(grille);
        this.grilleAdverse = grilleAdverse;
        grille.afficherDebug();
        System.out.println(">>> Création du joueur : " + nom); // Debug
        //this.grille.placerBateaux();
    }

    public void initialiser() {
        flotte.placerBateaux(grille);
    }



    public abstract void jouer();

    public boolean recevoirTir(int x, int y) {
        return grille.tirer(x, y);
    }

    public boolean aPerdu() {
        return grille.estTousCoules();
        /*boolean perdu = true;
        for (int i = 0; i < grille.getTaille(); i++) {
            for (int j = 0; j < grille.getTaille(); j++) {
                if(grille.getAffichageCase(j,j) == 'X') {//verifie bien si un bateau reste
                    perdu = false;
                }
            }
        }
        return perdu;*/
    }

    
    public void setGrilleAdverse(Grille grilleAdverse) {
        this.grilleAdverse = grilleAdverse;
    }

    public Grille getGrille() {
        return grille;
    }
    public String getNom() {
        return nom;
    }
}
