package modele;
import java.util.ArrayList;
import java.util.List;

/**
 * classe abstraite qui implemente l'interface Observable, et gère la liste des observateurs
 */
abstract class ModeleObservable implements Observable {
    /**
     * Liste des observateurs
     */
    private List<Observateur> observateurs = new ArrayList<>();

    /**
     * Ajoute un observateur
     * @param observateur observateur à ajouter
     */
    @Override
    public void ajouterObservateur(Observateur observateur) {
        observateurs.add(observateur);
    }

    /**
     * Supprime un observateur
     * @param observateur observateur à supprimer
     */
    @Override
    public void supprimerObservateur(Observateur observateur) {
        observateurs.remove(observateur);
    }

    /**
     * Notifie les observateurs
     */
    @Override
    public void notifierObservateurs() {
        System.out.println(">>> Notifiant " + observateurs.size() + " observateur(s)...");
        for (Observateur observateur : observateurs) {
            observateur.mettreAJour();
        }
    }
}