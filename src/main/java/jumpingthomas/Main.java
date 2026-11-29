package jumpingthomas;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main {

    public static void main(String[] args) {

        JFrame fenetre = new JFrame("Jumping Thomas");
        fenetre.setResizable(false);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Game moteur = new Game();
        characterController controller = new characterController(moteur);

        CardLayout cartes = new CardLayout();
        JPanel conteneur = new JPanel(cartes);

        MenuPrincipal menu = new MenuPrincipal(() -> {
            moteur.setChatSelectionne(false);
            cartes.show(conteneur, "jeu");
            moteur.nouvellePartie();
            moteur.requestFocusInWindow();
        }, () -> cartes.show(conteneur, "selection"));

        SelectionPersonnage selection = new SelectionPersonnage(
            () -> cartes.show(conteneur, "menu"),
            choixChat -> {
                moteur.setChatSelectionne(choixChat);
                cartes.show(conteneur, "jeu");
                moteur.nouvellePartie();
                moteur.requestFocusInWindow();
            }
        );

        moteur.setRetourMenu(() -> cartes.show(conteneur, "menu"));

        conteneur.add(menu, "menu");
        conteneur.add(selection, "selection");
        conteneur.add(moteur, "jeu");

        fenetre.add(conteneur);
        fenetre.pack();
        fenetre.setLocationRelativeTo(null);
        fenetre.setVisible(true);
    }
}
