package jumpingthomas;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MenuPrincipal extends JPanel {

    private static ImageIcon dispBouton = new ImageIcon("ButtonType.png");
    private static Image fond = new ImageIcon("fondMenu.png").getImage();

    public MenuPrincipal(Runnable lancerPartie, Runnable ouvrirPersonnalisation) {

        setPreferredSize(new Dimension(Game.LARGEUR, Game.HAUTEUR));
        setBackground(new Color(30, 30, 60));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        add(Box.createVerticalStrut(150));
        add(Box.createVerticalStrut(200));

        add(creerBouton("Lancer une partie", e -> lancerPartie.run()));
        add(Box.createVerticalStrut(20));

        add(creerBouton("Paramètres", e -> bientot()));
        add(Box.createVerticalStrut(20));

        add(creerBouton("Personnalisation", e -> ouvrirPersonnalisation.run()));
        add(Box.createVerticalStrut(20));

        add(creerBouton("Quitter", e -> System.exit(0)));
    }

    public static JButton creerBouton(String texte, ActionListener action) {

        JButton bouton = new JButton(texte, dispBouton);
        bouton.setFont(new Font("Arial", Font.BOLD, 22));
        bouton.setAlignmentX(CENTER_ALIGNMENT);
        bouton.setMaximumSize(new Dimension(300, 60));
        bouton.setFocusable(false);
        bouton.setHorizontalTextPosition(SwingConstants.CENTER);
        bouton.setVerticalTextPosition(SwingConstants.CENTER);
        bouton.setContentAreaFilled(false);
        bouton.setBorderPainted(false);
        bouton.addActionListener(action);

        return bouton;
    }

    private void bientot() {
        JOptionPane.showMessageDialog(this, "Bientôt disponible !");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (fond != null) {
            g.drawImage(fond, 0, 0, Game.LARGEUR, Game.HAUTEUR, this);
        }
    }
}
