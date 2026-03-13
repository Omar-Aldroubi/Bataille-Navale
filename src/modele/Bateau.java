package modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Bateau représentant un bateau
 */
public class Bateau {
    /**
     * Liste des coordonnées(x,y) representatnt les positions du bateau
     */
    private List<int[]> positions;
    
    /**
     * tableau de boolean qui indique si chaque partie du bateau a été touché ou pas
     * sa taille est la meme que lataille de la liste des positions
     */
    private boolean[] touches;

    /**
     * Indique si le bateau a été coulé
     */
    private boolean coule;
    /**
     * Constructeur du bateau
     * 
     */
    public Bateau() {
        this.positions = new ArrayList<>();
        //this.touches = new boolean[positions.size()];
        this.coule = false;
    }

    /**
     *  ajoute une position(x,y) à la liste des positions du bateau
     * @param x  
     * @param y 
     */
    public void ajouterPosition(int x, int y) {
        this.positions.add(new int[]{x, y});
    }

    /**
     * verifie si le bateau contient la position(x,y)
     * @param x coordonnée x de la case
     * @param y coordonnée y de la case
     * @return true si le bateau contient la position, false sinon
     */
    public boolean contientPosition(int x, int y) {
        for (int[] pos: positions) {
            if (pos[0] == x && pos[1] == y) {
                return true;
            }
        }
        return false;
    }


    /**
     * verifie si le bateau a été coulé(toutes ses parties ont été touchées)
     */
    public boolean estCoule() {
        return this.coule;
    }

    /**
     * verifie si le bateau a été coulé(toutes ses parties ont été touchées)
     * 
     * @return true si le bateau a été coulé, false sinon
     */
    /*public boolean estCoule() {
        for (boolean touche : touches) {
            if (!touche) {
                return false;
            }
        }
        return true;
    }*/

    /**
     * marque une partie du bateau comme touchée 
     * 
     * @param x coordonnée x de la case touchée
     * @param y coordonnée y de la case touchée
     */
    public void toucher(int x, int y) {
        for (int i = 0; i < positions.size(); i++) {
            if (positions.get(i)[0] == x && positions.get(i)[1] == y) {
                touches[i] = true;
                break;
            }
        }
    }

    /**
     * Récupère la liste des positions du bateau
     * @return la liste des positions
     */
    public List<int[]> getPositions() {
        return positions;
    }
}