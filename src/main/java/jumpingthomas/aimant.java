
package jumpingthomas;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;

public class Aimant {

    private int couloir;
    private double distance;
    private double distancePrecedente;

    private boolean collectee;

    public Aimant(int couloir) {
        this.couloir = couloir;
        this.distance = 100;
        this.distancePrecedente = 100;
        this.collectee = false;
    }

    // Faire avancer l'aimant vers le joueur
    public void avancer(double vitesse) {
        distancePrecedente = distance;
        distance -= vitesse;
    }

    // Dessiner l'aimant
    public void dessiner(Graphics g) {

        if (collectee) {
            return;
        }

        double e = Perspective.echelle(distance);

        int taille = (int) (Game.TAILLE * e);

        int x = Perspective.x(couloir, distance);
        int y = Perspective.ySol(distance) - taille;

        Graphics2D g2 = (Graphics2D) g;

        int epaisseur = Math.max(2, taille / 5);

        // Dessiner la forme de l'aimant
        g2.setStroke(new BasicStroke(epaisseur));

        g.setColor(Color.RED);

        g.drawArc(
            x - taille / 2,
            y - taille / 2,
            taille,
            taille,
            180,
            180
        );

        // Les deux extrémités de l'aimant
        g.setColor(Color.RED);

        g.fillRect(
            x - taille / 2,
            y,
            epaisseur,
            taille / 2
        );

        g.fillRect(
            x + taille / 2 - epaisseur,
            y,
            epaisseur,
            taille / 2
        );

        // Extrémité bleue
        g.setColor(Color.BLUE);

        g.fillRect(
            x - taille / 2,
            y + taille / 3,
            epaisseur,
            taille / 6
        );

        // Extrémité rouge
        g.setColor(Color.WHITE);

        g.fillRect(
            x + taille / 2 - epaisseur,
            y + taille / 3,
            epaisseur,
            taille / 6
        );

        // Contour
        g.setColor(Color.BLACK);

        g.drawArc(
            x - taille / 2,
            y - taille / 2,
            taille,
            taille,
            180,
            180
        );
    }

    // Vérifier si le joueur récupère l'aimant
    public boolean toucher(int couloirJoueur) {

        boolean memeCouloir = couloir == couloirJoueur;

        boolean franchitLeJoueur =
            distancePrecedente > 0 && distance <= 0;

        if (memeCouloir && franchitLeJoueur && !collectee) {
            collectee = true;
            return true;
        }

        return false;
    }

    public double getDistance() {
        return distance;
    }

    public boolean estCollectee() {
        return collectee;
    }
}
