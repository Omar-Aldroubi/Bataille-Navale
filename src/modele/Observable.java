package modele;

/**
 * Interface Observable permettant de notifier les observateurs
 */
public interface Observable {
    public void ajouterObservateur(Observateur o);
    public void supprimerObservateur(Observateur o);
    public void notifierObservateurs();
}