package modele;

/**
 * Classe Case représentant une case de la grille
 */
public class Case {
    /**
     * boolean indiquant si la case contient un bateau
     */
    private boolean contientBateau;

    /**
     * Etat de la case
     */
    private EtatCase etat;

    /**
     * Constructeur de la case
     * initialise la case sans bateau et intacte
     *  contientBateau = false
     * 
     */
    public Case() {
        this.contientBateau = false;
        this.etat = EtatCase.INTACTE;
    }

    /**
     * simule un tir sur la case
     * si la case contient un bateau, l'état devient TOUCHE
     * sinon l'état devient MANQUE
     * @return true si la case contient un bateau, false sinon
     */
    public boolean tirer(){
        if (this.contientBateau) {
            this.etat = EtatCase.TOUCHE;
            return true;
        } else {
            this.etat = EtatCase.MANQUE;
            return false;
        }
    }

    /**
     * Place un bateau sur la case
     */
    public void placerBateau() {
        this.contientBateau = true;
    }

    /**
     * Vérifie si la case contient un bateau
     * @return true si la case contient un bateau, false sinon
     */
    public boolean contientBateau() {
        return this.contientBateau;
    }

    /**
     * Vérifie si la case est touchée
     * @return true si la case est touchée, false sinon
     */
    public boolean estTouche() {
        return this.etat == EtatCase.TOUCHE;
    }

    /**
     * Enumération des états possibles d'une case
     */
    public enum EtatCase {
        TOUCHE,
        MANQUE,
        INTACTE,
    };

     /**
     * Récupère l'état de la case
     * @return l'état
     */
    public EtatCase getEtat() {
        return this.etat;
    }

}