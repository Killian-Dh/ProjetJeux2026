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
            MenuPrincipal.musique.stop();
            moteur.setChatSelectionne(false);
            cartes.show(conteneur, "jeu");
            moteur.nouvellePartie();
            moteur.requestFocusInWindow();
        }, () -> cartes.show(conteneur, "selection"));

        SelectionPersonnage selection = new SelectionPersonnage(
            () -> {
                cartes.show(conteneur, "menu");
                lancerMusiqueMenu();
            },
            choixChat -> {
                MenuPrincipal.musique.stop();
                moteur.setChatSelectionne(choixChat);
                cartes.show(conteneur, "jeu");
                moteur.nouvellePartie();
                moteur.requestFocusInWindow();
            }
        );

        moteur.setRetourMenu(() -> {
            cartes.show(conteneur, "menu");
            lancerMusiqueMenu();
        });

        conteneur.add(menu, "menu");
        conteneur.add(selection, "selection");
        conteneur.add(moteur, "jeu");

        fenetre.add(conteneur);
        fenetre.pack();
        fenetre.setLocationRelativeTo(null);
        fenetre.setVisible(true);
        lancerMusiqueMenu();
                     
    }
        // Lance la musique du menu depuis le début, en boucle, au volume choisi
    private static void lancerMusiqueMenu() {
        MenuPrincipal.musique.volume((float) Game.volumeMusique);
        MenuPrincipal.musique.jouer();        // remet au début et démarre
        MenuPrincipal.musique.boucle();       // puis tourne en boucle
    }
}
