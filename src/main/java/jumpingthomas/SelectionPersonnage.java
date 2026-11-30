package jumpingthomas;

import java.awt.*;
import java.awt.event.*;
import java.util.function.Consumer;
import javax.swing.*;

public class SelectionPersonnage extends JPanel {

    private final String[] noms = {"Cycliste", "Chat"};
    private final Image[] images = {
        new ImageIcon("cycliste_idle.png").getImage(),
        new ImageIcon("Chat.png").getImage()
    };

    private int choix = 0;
    private JLabel nomPersonnage;
    private JLabel apercu;

    public SelectionPersonnage(Runnable retour, Consumer<Boolean> lancer) {

        setPreferredSize(new Dimension(Game.LARGEUR, Game.HAUTEUR));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(30, 30, 60));

        add(Box.createVerticalStrut(70));

        JLabel titre = new JLabel("CHOISIS TON PERSONNAGE");
        titre.setFont(new Font("Arial", Font.BOLD, 30));
        titre.setForeground(Color.WHITE);
        titre.setAlignmentX(CENTER_ALIGNMENT);
        add(titre);

        add(Box.createVerticalStrut(40));

        nomPersonnage = new JLabel();
        nomPersonnage.setFont(new Font("Arial", Font.BOLD, 25));
        nomPersonnage.setForeground(Color.WHITE);
        nomPersonnage.setAlignmentX(CENTER_ALIGNMENT);
        add(nomPersonnage);

        add(Box.createVerticalStrut(15));

        apercu = new JLabel();
        apercu.setAlignmentX(CENTER_ALIGNMENT);
        add(apercu);

        add(Box.createVerticalStrut(20));

        JPanel navigation = new JPanel();
        navigation.setOpaque(false);

        JButton precedent = new JButton("< Précédent");
        JButton suivant = new JButton("Suivant >");

        precedent.addActionListener(e -> changerChoix(-1));
        suivant.addActionListener(e -> changerChoix(1));

        navigation.add(precedent);
        navigation.add(suivant);
        navigation.setAlignmentX(CENTER_ALIGNMENT);
        add(navigation);

        add(Box.createVerticalStrut(25));

        JButton jouer = MenuPrincipal.creerBouton("Jouer", e -> lancer.accept(choix == 1));
        add(jouer);

        add(Box.createVerticalStrut(15));

        JButton retourMenu = MenuPrincipal.creerBouton("Retour", e -> retour.run());
        add(retourMenu);

        actualiser();
    }

    private void changerChoix(int direction) {
        choix = (choix + direction + noms.length) % noms.length;
        actualiser();
    }

    private void actualiser() {
        nomPersonnage.setText(noms[choix]);

        Image image = images[choix];
        Image imageRedimensionnee = image.getScaledInstance(180, 300, Image.SCALE_SMOOTH);
        apercu.setIcon(new ImageIcon(imageRedimensionnee));
    }
}
