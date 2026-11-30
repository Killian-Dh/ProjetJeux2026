package jumpingthomas;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.event.ActionListener;
import java.util.function.Consumer;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingConstants;
import javax.swing.JFrame;
import javax.swing.BorderFactory;
import javax.swing.JComponent;


public class MenuPrincipal extends JPanel {

    public static Son musique = new Son("ThemeMenu.wav");
    private static ImageIcon dispBouton = new ImageIcon(Ressources.image("ButtonType.png"));
    private static ImageIcon dispBoutonCroix = new ImageIcon(Ressources.image("Croix.png"));
    
    
    private JButton boutonCroixPerso;
    private JButton boutonPlus;
    private static ImageIcon dispBoutonPlus = new ImageIcon(Ressources.image("flecheDroite.png"));
    private JButton boutonMoins;
    private static ImageIcon dispBoutonMoins = new ImageIcon(Ressources.image("flecheGauche.png"));
    private JLabel titrePersonalisation;
    private static Image cases = Ressources.image("cadre.png");
    private static Image style0 = Ressources.image("velo.png");
    private static Image style1 = Ressources.image("moto.png");
    
    private JButton boutonCroixParam;
    private Image touches = Ressources.image("touches.png");
    private JLabel texteVolSon;
    private JLabel texteVolMusique;
    private JLabel titreParametre;
    private JPanel sliderSon;
    private JPanel sliderMusique;

    private JButton boutonLancer;
    private JButton boutonParametres;
    private JButton boutonPerso;
    private JButton boutonQuitter;

    private static Image fond = Ressources.image("fondMenu.png");
    private static Image FondParametres = Ressources.image("PageParametre.png");
    private boolean afficherParametres = false;
    private boolean afficherPersonalisation = false;
    private static String nbpiece = "";
    private JLabel etiquette;
    private static Image logoPiece = Ressources.image("piece.png");

    public static int selectedType = 0; //Style séelectionné
    

    
    public MenuPrincipal(Runnable lancerPartie, Runnable ouvrirPersonnalisation) {

        setPreferredSize(new Dimension(Game.LARGEUR, Game.HAUTEUR));
        setBackground(new Color(30, 30, 60));
        setLayout(null);

        int boutonLarg = 300;
        int boutonHaut = 60;
        int boutonX = (Game.LARGEUR - boutonLarg) / 2;

        boutonLancer = creerBouton("Lancer une partie", e -> lancerPartie.run());
        boutonLancer.setBounds(boutonX, 350, boutonLarg, boutonHaut);
        add(boutonLancer);

        boutonParametres = creerBouton("Paramètres", e -> DispParametres());
        boutonParametres.setBounds(boutonX, 430, boutonLarg, boutonHaut);
        add(boutonParametres);

        boutonPerso = creerBouton("Personnalisation", e -> ouvrirPersonnalisation.run());
        boutonPerso.setBounds(boutonX, 510, boutonLarg, boutonHaut);
        add(boutonPerso);

        boutonQuitter = creerBouton("Quitter", e -> System.exit(0));
        boutonQuitter.setBounds(boutonX, 590, boutonLarg, boutonHaut);
        add(boutonQuitter);

        Parametres();
    }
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

    private void majVisibilite() {
        boolean menu = !afficherParametres && !afficherPersonalisation;
        for (Component c : new Component[] {boutonLancer, boutonParametres, boutonPerso, boutonQuitter}) {
            c.setVisible(menu);
        }
        for (Component c : new Component[] {boutonCroixParam, texteVolMusique, texteVolSon, titreParametre, sliderSon, sliderMusique}) {
            c.setVisible(afficherParametres);
        }

        for (Component c : new Component[] {boutonCroixPerso, boutonPlus, boutonMoins, titrePersonalisation}) {
            c.setVisible(afficherPersonalisation);
        }
        repaint();
    }

    private void DispPersonalisation()
    {
        afficherPersonalisation = !afficherPersonalisation;
        majVisibilite();
    }

    private void Personnalisation()
    {
        boutonsPerso();
        textPersonalisation();
    }

    private void textPersonalisation()
    {
        titrePersonalisation = new JLabel("PERSONALISATION");
        titrePersonalisation.setFont(new Font("Arial", Font.BOLD, 27));
        titrePersonalisation.setForeground(Color.BLACK);
        titrePersonalisation.setBounds(Game.LARGEUR/2 -130, 350, 300, 30);
        titrePersonalisation.setVisible(false);
        add(titrePersonalisation);
    }

    private void boutonsPerso()
    {
        boutonCroixPerso = new JButton(dispBoutonCroix);
        boutonCroixPerso.setFocusable(false);
        boutonCroixPerso.setContentAreaFilled(false);
        boutonCroixPerso.setBorderPainted(false);
        boutonCroixPerso.addActionListener(e -> DispPersonalisation());
        boutonCroixPerso.setBounds(330, 665, 35, 35);
        boutonCroixPerso.setVisible(false);
        add(boutonCroixPerso);

        boutonPlus = new JButton(dispBoutonPlus);
        boutonPlus.setFocusable(false);
        boutonPlus.setContentAreaFilled(false);
        boutonPlus.setBorderPainted(false);
        boutonPlus.addActionListener(e -> {
            if (selectedType < 1)
            {
                selectedType += 1;
            }
            repaint();
        });
        boutonPlus.setBounds(250, 565, 70, 70);
        boutonPlus.setVisible(false);
        add(boutonPlus);

        boutonMoins = new JButton(dispBoutonMoins);
        boutonMoins.setFocusable(false);
        boutonMoins.setContentAreaFilled(false);
        boutonMoins.setBorderPainted(false);
        boutonMoins.addActionListener(e -> {
            if (selectedType > 0)
            {
                selectedType -= 1;
            }
            repaint();
        });
        boutonMoins.setBounds(130, 565, 70, 70);
        boutonMoins.setVisible(false);
        add(boutonMoins);
    }

    private void DispParametres()
    {
        afficherParametres = !afficherParametres;
        majVisibilite();
    }

    private void Parametres()
    {
        textParametres();
        boutonsParam();

        sliderSon = SliderParametres(Game.volumeSon, v -> Game.volumeSon = v);
        sliderSon.setBounds(80, 405, 280, 80);
        sliderSon.setVisible(false);
        add(sliderSon);

        sliderMusique = SliderParametres(Game.volumeMusique, v -> {
            Game.volumeMusique = v;
            musique.volume(v.floatValue());
        });
        sliderMusique.setBounds(80, 475, 280, 80);
        sliderMusique.setVisible(false);
        add(sliderMusique);
    }

    private void textParametres()
    {
        texteVolSon = new JLabel("Volume du son :");
        texteVolSon.setFont(new Font("Arial", Font.BOLD, 20));
        texteVolSon.setForeground(Color.BLACK);
        texteVolSon.setBounds(85, 400, 200, 30);
        texteVolSon.setVisible(false);
        add(texteVolSon);

        texteVolMusique = new JLabel("Volume de la musique :");
        texteVolMusique.setFont(new Font("Arial", Font.BOLD, 20));
        texteVolMusique.setForeground(Color.BLACK);
        texteVolMusique.setBounds(85, 470, 200, 30);
        texteVolMusique.setVisible(false);
        add(texteVolMusique);

        titreParametre = new JLabel("PARAMETRES");
        titreParametre.setFont(new Font("Arial", Font.BOLD, 30));
        titreParametre.setForeground(Color.BLACK);
        titreParametre.setBounds(Game.LARGEUR/2 -110, 350, 300, 30);
        titreParametre.setVisible(false);
        add(titreParametre);
    }

    private void boutonsParam()
    {
        boutonCroixParam = new JButton(dispBoutonCroix);
        boutonCroixParam.setFocusable(false);
        boutonCroixParam.setContentAreaFilled(false);
        boutonCroixParam.setBorderPainted(false);
        boutonCroixParam.addActionListener(e -> DispParametres());

        boutonCroixParam.setBounds(330, 620, 35, 35);
        boutonCroixParam.setVisible(false);
        add(boutonCroixParam);
    }

    private JPanel SliderParametres(double valeurInitiale, Consumer<Double> onChange)
    {
        JSlider slider = new JSlider(0, 100, (int) (valeurInitiale * 100));
        slider.setOpaque(false);

        slider.addChangeListener(e -> {
            double v = slider.getValue() / 100.0;
            onChange.accept(v);
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.add(slider, BorderLayout.CENTER);

        return panel;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (fond != null) {
            g.drawImage(fond, 0, 0, Game.LARGEUR, Game.HAUTEUR, this);
            if (afficherParametres) {
                int imageLarg = FondParametres.getWidth(this);
                int toucheLarg = touches.getWidth(this);
                g.drawImage(FondParametres, (Game.LARGEUR - imageLarg)/2, 325, 325, 350, this);
                g.drawImage(touches, (Game.LARGEUR - toucheLarg)/2-20, 520, 140, 140, this);
                
            }

            if (!afficherParametres) 
            {
                int pieceLarg = logoPiece.getWidth(this);
                g.setColor(new Color(150, 30, 30));
                g.fillRoundRect(Game.LARGEUR - 90, 20, 80, 43, 10, 10);
                g.setColor(new Color(196, 202, 220));
                g.fillRoundRect(Game.LARGEUR - 93, 20, 80, 40, 10, 10);
                g.setColor(Color.BLACK);
                g.setFont(new Font("Arial", Font.BOLD, 20));
                g.drawString(String.valueOf(Game.totalPieces), Game.LARGEUR - 50,47);   // x, y
                g.drawImage(logoPiece, Game.LARGEUR - 85, 25, 30, 30, this);
            }

            if (afficherPersonalisation) {
                int fondLarg = FondParametres.getWidth(this);
                int casesLarg = cases.getWidth(this);
                g.drawImage(FondParametres, (Game.LARGEUR - fondLarg)/2, 325, 325, 400, this);
                g.drawImage(cases, Game.LARGEUR/2 - casesLarg+25, 400, 150, 150, this);
                switch (selectedType)
                {
                    case 0:
                        g.drawImage(style0, Game.LARGEUR/2 - casesLarg/2, 415, 100, 100, this);
                        break;
                    case 1 :
                        g.drawImage(style1, Game.LARGEUR/2 -casesLarg/2, 415, 100, 100, this);
                        break;
                }
            }
                     
            
        }
    }
}
