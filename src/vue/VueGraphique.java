package vue;

import modele.Observateur;
import modele.Partie;
import modele.Case;
import modele.Grille;

import javax.swing.*;
import java.awt.*;

public class VueGraphique extends JFrame implements Observateur {

    private Partie partie;
    private JPanel grillePanel;
    private JPanel grilleJoueurPanel;
    private JPanel grilleAdversairePanel;
    private JPanel grillesContainer;

    public VueGraphique(Partie partie) {
        this.partie = partie;
        partie.ajouterObservateur(this); // \uD83D\uDD25 Vue s’abonne au modèle

        setTitle("Bataille Navale - Vue Graphique");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setLocationRelativeTo(null);

        initUI();

        setVisible(true);
    }

    private void initUI() {
        grillesContainer = new JPanel(new GridLayout(1, 2)); // Grilles côte à côte
    
        grilleJoueurPanel = new JPanel();
        grilleAdversairePanel = new JPanel();
    
        grilleJoueurPanel.setLayout(new GridLayout(10, 10));
        grilleAdversairePanel.setLayout(new GridLayout(10, 10));
    
        grillesContainer.add(new JScrollPane(avecTitre(grilleJoueurPanel, "Votre grille")));
        grillesContainer.add(new JScrollPane(avecTitre(grilleAdversairePanel, "Grille ennemie")));
    
        add(grillesContainer, BorderLayout.CENTER);
    
        mettreAJour(); // Premier affichage
    }

    private void ajouterCases(Grille grille) {
        grillePanel.removeAll();
        int taille = grille.getTaille();
    
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                Case c = grille.getCase(i, j);
                JButton bouton = new JButton();
    
                switch (c.getEtat()) {
                    case TOUCHE:
                        bouton.setBackground(Color.RED);
                        bouton.setText("X");
                        bouton.setEnabled(false);
                        break;
                    case MANQUE:
                        bouton.setBackground(Color.BLUE);
                        bouton.setText("o");
                        bouton.setEnabled(false);
                        break;
                    case INTACTE:
                        bouton.setBackground(Color.LIGHT_GRAY);
                        bouton.setText("");
                        bouton.setEnabled(true);
    
                        // \uD83D\uDD25 Action listener pour tirer
                        int finalI = i;
                        int finalJ = j;
                        bouton.addActionListener(e -> {
                            partie.tirHumain(finalI, finalJ);
                        });
                        break;
                }
    
                grillePanel.add(bouton);
            }
        }
    
        grillePanel.revalidate();
        grillePanel.repaint();
    }
    

        @Override
    public void mettreAJour() {
        afficherGrilleJoueur(partie.getJoueur1().getGrille());
        afficherGrilleAdversaire(partie.getJoueur2().getGrille());
    }

    private void afficherGrilleJoueur(Grille grille) {
        grilleJoueurPanel.removeAll();
    
        for (int i = 0; i < grille.getTaille(); i++) {
            for (int j = 0; j < grille.getTaille(); j++) {
                Case c = grille.getCase(i, j);
                JButton bouton = new JButton();
    
                if (c.getEtat() == Case.EtatCase.TOUCHE) {
                    bouton.setBackground(Color.RED); // \uD83D\uDD34 bateau touché
                    bouton.setText("X");
                } else if (c.getEtat() == Case.EtatCase.MANQUE) {
                    bouton.setBackground(Color.GREEN); // \uD83D\uDFE2 tir dans l’eau
                    bouton.setText("o");
                } else if (c.contientBateau()) {
                    bouton.setBackground(Color.GRAY); // Bateau non touché
                    bouton.setText("");
                } else {
                    bouton.setBackground(Color.LIGHT_GRAY); // vide
                    bouton.setText("");
                }
    
                bouton.setEnabled(false);
                grilleJoueurPanel.add(bouton);
            }
        }
    
        grilleJoueurPanel.revalidate();
        grilleJoueurPanel.repaint();
    }

    private void afficherGrilleAdversaire(Grille grille) {
        grilleAdversairePanel.removeAll();
    
        for (int i = 0; i < grille.getTaille(); i++) {
            for (int j = 0; j < grille.getTaille(); j++) {
                Case c = grille.getCase(i, j);
                JButton bouton = new JButton();
    
                switch (c.getEtat()) {
                    case TOUCHE:
                        bouton.setBackground(Color.RED); // \uD83D\uDD34 touché
                        bouton.setText("X");
                        bouton.setEnabled(false);
                        break;
                    case MANQUE:
                        bouton.setBackground(Color.GREEN); // \uD83D\uDFE2 manqué
                        bouton.setText("o");
                        bouton.setEnabled(false);
                        break;
                    case INTACTE:
                    default:
                        bouton.setBackground(Color.LIGHT_GRAY);
                        bouton.setText("");
                        bouton.setEnabled(true);
                
                        int finalI = i;
                        int finalJ = j;
                        bouton.addActionListener(e -> {
                            partie.tirHumain(finalI, finalJ);
                        });
                        break;
                }
    
                grilleAdversairePanel.add(bouton);
            }
        }
    
        grilleAdversairePanel.revalidate();
        grilleAdversairePanel.repaint();
    }
    private JPanel avecTitre(JPanel panel, String titre) {
        JPanel container = new JPanel(new BorderLayout());
        JLabel label = new JLabel(titre, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        container.add(label, BorderLayout.NORTH);
        container.add(panel, BorderLayout.CENTER);
        return container;
    }
}