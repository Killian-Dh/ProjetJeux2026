package jumpingthomas;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/** Test visuel isolé de Route V2 : n'instancie ni Game, ni Main, ni obstacles. */
public final class RouteV2Preview extends JPanel {
    private final RouteV2Renderer route = new RouteV2Renderer(450, 800, 800 / 3);

    public RouteV2Preview() {
        setPreferredSize(new Dimension(450, 800));
        new Timer(16, e -> {
            route.mettreAJour(0.5);
            repaint();
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        route.dessiner(g, this);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Jumping Thomas - Route V2 (test isolé)");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setResizable(false);
            f.add(new RouteV2Preview());
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
