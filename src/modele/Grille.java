package modele;

/**
 * Classe Grille représentant la grille de jeu
 */
public class Grille {
    /**
     * La grille est un tableau de cases
     */
    private Case[][] cases;
    
    /**
     * La taille de la grille
     */
    private int taille;

    /**
     * Constructeur de la grille
     * @param taille taille de la grille
     */
    public Grille(int taille) {
        this.taille = taille;
        cases = new Case[taille][taille];
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                cases[i][j] = new Case();
            }
        }
    }

    /**
     * Retourne le caractere correspondant à l'état d'une case
     * @param i ligne
     * @param j colonne
     * @return caractere representant la case
     */
    public char getAffichageCase(int i, int j) {
        if (cases[i][j].estTouche()) {
            return cases[i][j].contientBateau() ? 'X' : 'o'; //X=Touche, o=manque
        }
        return '.'; //'.' = non révélé encore
    }

    /**
     * Récupère une case de la grille
     * @param x coordonnée x
     * @param y coordonnée y
     * @return la case
     */
    public Case getCase(int x, int y) {
        return cases[x][y];
    }

    /**
     * Récupère la taille de la grille
     * @return la taille
     */
    public int getTaille() {
        return this.taille;
    }

    /**
     * Tire sur une case de la grille
     * @param x coordonnée x
     * @param y coordonnée y
     * @return true si la case contient un bateau, false sinon
     */    
    public boolean tirer(int x, int y) {
        return cases[x][y].tirer();
    }


    public void afficherDebug() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                System.out.print(getAffichageCase(i, j) + " ");
            }
            System.out.println();
        }
    }

    /**
     * place un bateau sur la grille
     * 
     * @param x coordonnée x de la case
     * @param y coordonnée y de la case
     */
    public void placerBateau(int x, int y) {
        cases[x][y].placerBateau(); // Marque la case comme occupée par un bateau
    }

    /**
     * verifie si tous les bateaux de la grille sont coulés
     * @return true si tous les bateaux sont coulés, false sinon
     */
    public boolean estTousCoules() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (cases[i][j].contientBateau() && !cases[i][j].estTouche()){    
                    return false;
                }
            }
        }
        return true;
    }
}