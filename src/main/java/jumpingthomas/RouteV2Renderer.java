package jumpingthomas;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

/**
 * Décor uniquement : univers + Rainbow Road.
 * Compatible avec le Game.java existant.
 */
public final class RouteV2Renderer {
    private final int largeur;
    private final int hauteur;
    private final int horizon;
    private final double centre;
    private final BufferedImage fondCosmique;
    private final BufferedImage panorama;

    private double avance = 0.0;

    public RouteV2Renderer(int largeur, int hauteur, int horizon) {
        if (largeur <= 0 || hauteur <= 0 || horizon <= 0 || horizon >= hauteur) {
            throw new IllegalArgumentException("Dimensions de route incorrectes");
        }
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.horizon = horizon;
        this.centre = largeur / 2.0;

        BufferedImage portal = charger("/images/fond_portal_cosmique.jpg");
        fondCosmique = portal != null ? portal : charger("/images/espace.jpg");
        panorama = preparerPanorama();
    }

    public void mettreAJour(double vitesse) {
        double pas = 0.004 + Math.max(0.0, Math.min(vitesse, 12.0)) * 0.0028;
        avance += pas;
        if (avance >= 10000.0) avance -= 10000.0;
    }

    public void reinitialiser() {
        avance = 0.0;
    }

    /** Dessin du décor AVANT obstacles et cycliste. */
    public void dessiner(Graphics g, Component observer) {
        Graphics2D d = (Graphics2D) g.create();
        d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        dessinerUnivers(d, observer);
        dessinerParticulesLaterales(d);
        dessinerPiste(d);
        dessinerGrille(d);
        dessinerHaloRoute(d);
        dessinerRefletsDePiste(d);
        dessinerLignesVoies(d);
        dessinerBordures(d);
        dessinerEtoilesBord(d);

        d.dispose();
    }

    /** Un seul panorama continu, sans raccord horizontal a l'horizon.
     *  La partie haute garde le portail dans le ciel; le paysage s'etire
     *  progressivement vers le premier plan. Calcul une seule fois.
     */
    private BufferedImage preparerPanorama() {
        BufferedImage rendu = new BufferedImage(largeur, hauteur, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = rendu.createGraphics();
        g.setColor(new Color(5, 4, 22));
        g.fillRect(0, 0, largeur, hauteur);
        if (fondCosmique != null) {
            int hSource = fondCosmique.getHeight();
            BufferedImage source = new BufferedImage(largeur, hSource, BufferedImage.TYPE_INT_RGB);
            Graphics2D sg = source.createGraphics();
            sg.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            sg.drawImage(fondCosmique, 0, 0, largeur, hSource, null);
            sg.dispose();
            int[] pixels = source.getRGB(0, 0, largeur, hSource, null, 0, largeur);
            int[] ligne = new int[largeur];
            // Projection verticale douce: le haut reste compact, le bas s'ouvre.
            for (int y = 0; y < hauteur; y++) {
                double cible = y / (double) Math.max(1, hauteur - 1);
                double lo = 0, hi = 1;
                for (int n = 0; n < 20; n++) {
                    double t = (lo + hi) / 2;
                    double projection = .56 * t + .44 * t * t * t;
                    if (projection < cible) lo = t; else hi = t;
                }
                double sy = (lo + hi) * .5 * (hSource - 1);
                int a = (int) sy, b = Math.min(a + 1, hSource - 1);
                double f = sy - a;
                for (int x = 0; x < largeur; x++) {
                    int p = pixels[a * largeur + x], q = pixels[b * largeur + x];
                    int r = (int)Math.round(((p >> 16) & 255) * (1-f) + ((q >> 16) & 255) * f);
                    int v = (int)Math.round(((p >> 8) & 255) * (1-f) + ((q >> 8) & 255) * f);
                    int z = (int)Math.round((p & 255) * (1-f) + (q & 255) * f);
                    ligne[x] = 0xff000000 | (r << 16) | (v << 8) | z;
                }
                rendu.setRGB(0, y, largeur, 1, ligne, 0, largeur);
            }
        }
        // Un voile discret seulement, pour garder les obstacles lisibles.
        g.setPaint(new GradientPaint(0, 0, new Color(10, 4, 30, 0),
                0, hauteur, new Color(15, 6, 45, 75)));
        g.fillRect(0, 0, largeur, hauteur);
        g.dispose();
        return rendu;
    }

    private void dessinerUnivers(Graphics2D d, Component observer) {
        d.drawImage(panorama, 0, 0, observer);
        dessinerEtoilesFond(d);
    }

    /** Poussiere cosmique en mouvement, uniquement a l'exterieur de la piste. */
    private void dessinerParticulesLaterales(Graphics2D d) {
        for (int i = 0; i < 30; i++) {
            double t = fract(avance * .48 + i * .61803398875);
            int y = (int)yProfondeur(t);
            int cote = i % 2;
            int bord = xVoie(cote, y);
            double ecart = (20 + 145 * fract(i * .41421356)) * (.32 + .68 * t);
            int x = bord + (int)(cote == 0 ? -ecart : ecart);
            if (x < 0 || x >= largeur) continue;
            int r = 1 + (int)(t * 2);
            int alpha = (int)(120 * Math.min(1, Math.min(t * 12, (1-t) * 12)));
            Color teinte = i % 3 == 0 ? new Color(255, 180, 86, alpha)
                    : new Color(130, 210, 255, alpha);
            d.setColor(teinte);
            d.setStroke(new BasicStroke(Math.max(1f, r * .65f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            d.drawLine(x, y, x + (cote == 0 ? -r : r), y + 2 + 3*r);
            d.setColor(new Color(255, 250, 245, alpha));
            d.fillOval(x-r/2, y-r/2, r, r);
        }
    }

    private void halo(Graphics2D d, float cx, float cy, float rayon, Color c) {
        d.setPaint(new java.awt.RadialGradientPaint(
                new Point2D.Float(cx, cy), rayon,
                new float[]{0f, 1f},
                new Color[]{c, new Color(c.getRed(), c.getGreen(), c.getBlue(), 0)}));
        d.fillOval((int)(cx - rayon), (int)(cy - rayon), (int)(rayon * 2), (int)(rayon * 2));
    }

    private void dessinerEtoilesFond(Graphics2D d) {
        for (int i = 0; i < 170; i++) {
            int x = (i * 97 + 37) % largeur;
            int y = (i * 131 + 19) % hauteur;
            int taille = 1 + (i % 11 == 0 ? 2 : 0);
            int a = 50 + (i % 5) * 18;
            d.setColor(new Color(245, 240, 255, a));
            d.fillOval(x, y, taille, taille);
            if (i % 16 == 0) {
                d.setColor(new Color(255, 255, 255, 85));
                d.setStroke(new BasicStroke(1f));
                d.drawLine(x - 3, y, x + 3, y);
                d.drawLine(x, y - 3, x, y + 3);
            }
        }
    }

    /** Route droite et compatible avec le placement des couloirs du joueur. */
    private double demiLargeur(double y) {
        double t = borner((y - horizon) / (hauteur - (double) horizon));
        return 18.0 + (262.0 * largeur / 450.0 - 18.0) * t;
    }

    private int xVoie(double fraction, double y) {
        double demi = demiLargeur(y);
        return (int) Math.round(centre - demi + fraction * demi * 2.0);
    }

    private double yProfondeur(double t) {
        return horizon + (hauteur - horizon) * Math.pow(borner(t), 1.55);
    }

    private static double borner(double v) {
        return Math.max(0.0, Math.min(1.0, v));
    }

    private static double fract(double v) {
        return v - Math.floor(v);
    }

    private Shape formeRoute() {
        Polygon piste = new Polygon();
        piste.addPoint(xVoie(0, horizon), horizon);
        piste.addPoint(xVoie(1, horizon), horizon);
        piste.addPoint(xVoie(1, hauteur), hauteur);
        piste.addPoint(xVoie(0, hauteur), hauteur);
        return piste;
    }

    private void dessinerPiste(Graphics2D d) {
        Shape piste = formeRoute();

        // gros halo rose autour de la route
        d.setColor(new Color(255, 70, 220, 75));
        d.setStroke(new BasicStroke(22, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        d.drawLine(xVoie(0, horizon), horizon, xVoie(0, hauteur), hauteur);
        d.drawLine(xVoie(1, horizon), horizon, xVoie(1, hauteur), hauteur);

        d.setColor(new Color(35, 10, 88));
        d.fill(piste);
    }

    private void dessinerGrille(Graphics2D d) {
        Shape ancien = d.getClip();
        d.clip(formeRoute());

        final int lignes = 24;
        final int colonnes = 9;
        double decalage = fract(avance * 1.3);
        long cycle = (long) Math.floor(avance * 1.3);

        for (int i = -1; i <= lignes; i++) {
            double p1 = (i + decalage) / lignes;
            double p2 = (i + 1 + decalage) / lignes;
            if (p2 <= 0 || p1 >= 1) continue;

            int yHaut = (int) Math.round(yProfondeur(p1));
            int yBas = (int) Math.ceil(yProfondeur(p2)) + 1;
            if (yBas <= yHaut) continue;

            for (int j = 0; j < colonnes; j++) {
                double u1 = j / (double) colonnes;
                double u2 = (j + 1.0) / colonnes;
                Polygon dalle = new Polygon();
                dalle.addPoint(xVoie(u1, yHaut), yHaut);
                dalle.addPoint(xVoie(u2, yHaut), yHaut);
                dalle.addPoint(xVoie(u2, yBas), yBas);
                dalle.addPoint(xVoie(u1, yBas), yBas);

                float teinte = (float) fract(0.88 - 0.029 * (i + cycle)
                        + 0.070 * j + 0.026 * Math.sin((i + cycle) * 0.31));
                Color vive = Color.getHSBColor(teinte, 0.70f, 1.0f);
                Color claire = eclaircir(vive, 0.44);
                Color sombre = assombrir(vive, 0.08);
                d.setPaint(new GradientPaint(0, yHaut, claire, 0, yBas, sombre));
                d.fillPolygon(dalle);

                d.setColor(new Color(255, 255, 255, 82));
                d.setStroke(new BasicStroke(0.8f));
                d.drawLine(xVoie(u1, yHaut), yHaut, xVoie(u2, yHaut), yHaut);
                d.setColor(new Color(255, 255, 255, 34));
                d.drawLine(xVoie(u1, yHaut), yHaut, xVoie(u1, yBas), yBas);
            }
        }

        // voile lumineux central
        d.setPaint(new GradientPaint((int) centre, horizon, new Color(255, 255, 255, 35),
                (int) centre, hauteur, new Color(255, 255, 255, 0)));
        d.fillRect((int) centre - 28, horizon, 56, hauteur - horizon);

        d.setClip(ancien);
    }

    private void dessinerHaloRoute(Graphics2D d) {
        Shape ancien = d.getClip();
        d.clip(formeRoute());
        halo(d, (float) centre, hauteur * .83f, largeur * .65f, new Color(255, 255, 255, 24));
        halo(d, (float) centre, hauteur * .78f, largeur * .55f, new Color(70, 200, 255, 18));
        d.setClip(ancien);
    }

    private void dessinerRefletsDePiste(Graphics2D d) {
        Shape ancien = d.getClip();
        d.clip(formeRoute());

        for (int i = 0; i < 30; i++) {
            double profondeur = .08 + fract(i * .381966) * .90;
            int y = (int) yProfondeur(profondeur);
            double u = .08 + fract(i * .618034) * .84;
            int x = xVoie(u, y);
            int r = Math.max(1, (int) (1 + 4 * profondeur));
            d.setColor(new Color(255, 255, 255, 55 + i % 5 * 20));
            d.fillOval(x - r, y - r, r * 2, r * 2);
            if (i % 5 == 0) {
                d.setColor(new Color(255, 255, 255, 92));
                d.setStroke(new BasicStroke(1.2f));
                d.drawLine(x - 3 * r, y, x + 3 * r, y);
                d.drawLine(x, y - 3 * r, x, y + 3 * r);
            }
        }

        // mini traits lumineux diagonaux
        for (int i = 0; i < 14; i++) {
            double t = fract(avance * 0.7 + i * 0.123);
            int y1 = (int) yProfondeur(t);
            int y2 = Math.min(hauteur, y1 + 18 + i * 2);
            int x1 = xVoie(0.15 + (i % 6) * 0.12, y1);
            int x2 = x1 + 8 + i;
            d.setColor(new Color(255, 255, 255, 24));
            d.setStroke(new BasicStroke(1f));
            d.drawLine(x1, y1, x2, y2);
        }

        d.setClip(ancien);
    }

    private void dessinerLignesVoies(Graphics2D d) {
        // lignes centrales blanches/bleu néon
        dessinerTraitLaser(d, xVoie(1.0 / 3.0, horizon), horizon, xVoie(1.0 / 3.0, hauteur), hauteur,
                new Color(155, 225, 255), 12.0f, 6.0f, 2.8f);
        dessinerTraitLaser(d, xVoie(2.0 / 3.0, horizon), horizon, xVoie(2.0 / 3.0, hauteur), hauteur,
                new Color(155, 225, 255), 12.0f, 6.0f, 2.8f);
    }

    private void dessinerBordures(Graphics2D d) {
        // ligne rose très lumineuse au bord de piste
        dessinerTraitLaser(d, xVoie(0, horizon), horizon, xVoie(0, hauteur), hauteur,
                new Color(255, 85, 220), 16.0f, 8.4f, 3.0f);
        dessinerTraitLaser(d, xVoie(1, horizon), horizon, xVoie(1, hauteur), hauteur,
                new Color(255, 85, 220), 16.0f, 8.4f, 3.0f);

        // rail jaune/orange externe comme sur l'image de référence
        dessinerTraitLaser(d, xVoie(0, horizon) - 5, horizon, xVoie(0, hauteur) - 17, hauteur,
                new Color(255, 210, 70), 12.0f, 5.6f, 2.2f);
        dessinerTraitLaser(d, xVoie(1, horizon) + 5, horizon, xVoie(1, hauteur) + 17, hauteur,
                new Color(255, 210, 70), 12.0f, 5.6f, 2.2f);

        // rail bleu extérieur supplémentaire pour un effet laser plus riche
        dessinerTraitLaser(d, xVoie(0, horizon) - 8, horizon, xVoie(0, hauteur) - 21, hauteur,
                new Color(100, 220, 255), 7.5f, 3.4f, 1.5f);
        dessinerTraitLaser(d, xVoie(1, horizon) + 8, horizon, xVoie(1, hauteur) + 21, hauteur,
                new Color(100, 220, 255), 7.5f, 3.4f, 1.5f);
    }

    private void dessinerTraitLaser(Graphics2D d, int x1, int y1, int x2, int y2,
                                    Color halo, float grand, float moyen, float fin) {
        d.setStroke(new BasicStroke(grand, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        d.setColor(new Color(halo.getRed(), halo.getGreen(), halo.getBlue(), 42));
        d.drawLine(x1, y1, x2, y2);
        d.setStroke(new BasicStroke(moyen, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        d.setColor(new Color(halo.getRed(), halo.getGreen(), halo.getBlue(), 132));
        d.drawLine(x1, y1, x2, y2);
        d.setStroke(new BasicStroke(fin, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        d.setColor(new Color(250, 255, 255, 245));
        d.drawLine(x1, y1, x2, y2);
    }

    private void dessinerEtoilesBord(Graphics2D d) {
        for (int i = 0; i < 10; i++) {
            double t = fract((i + fract(avance * 1.3)) / 10.0);
            if (t < .05 || t > .98) continue;
            int y = (int) yProfondeur(t);
            int taille = 2 + (int) Math.round(14 * t);
            for (int cote = 0; cote < 2; cote++) {
                int x = xVoie(cote, y) + (cote == 0 ? -9 - taille : 9 + taille);
                Polygon etoile = polygoneEtoile(x, y - taille, taille);
                d.setColor(new Color(255, 200, 70, 72));
                d.fillOval(x - taille - 7, y - 2 * taille - 6, taille * 2 + 14, taille * 2 + 14);
                d.setColor(new Color(255, 238, 128));
                d.fillPolygon(etoile);
                d.setColor(new Color(255, 251, 221));
                d.setStroke(new BasicStroke(1.5f));
                d.drawPolygon(etoile);
            }
        }
    }

    private Polygon polygoneEtoile(int cx, int cy, int rayon) {
        Polygon p = new Polygon();
        for (int i = 0; i < 10; i++) {
            double angle = -Math.PI / 2 + i * Math.PI / 5;
            double r = i % 2 == 0 ? rayon : rayon * .42;
            p.addPoint((int) (cx + r * Math.cos(angle)), (int) (cy + r * Math.sin(angle)));
        }
        return p;
    }

    private static Color eclaircir(Color a, double f) {
        return new Color((int) (a.getRed() * (1 - f) + 255 * f),
                (int) (a.getGreen() * (1 - f) + 255 * f),
                (int) (a.getBlue() * (1 - f) + 255 * f));
    }

    private static Color assombrir(Color a, double f) {
        return new Color((int) (a.getRed() * (1 - f)),
                (int) (a.getGreen() * (1 - f)),
                (int) (a.getBlue() * (1 - f)));
    }

    private static BufferedImage charger(String resource) {
        try (InputStream in = RouteV2Renderer.class.getResourceAsStream(resource)) {
            if (in == null) {
                System.err.println("[RouteV2Renderer] Image absente : " + resource);
                return null;
            }
            return ImageIO.read(in);
        } catch (IOException e) {
            System.err.println("[RouteV2Renderer] Erreur image " + resource + " : " + e.getMessage());
            return null;
        }
    }
}
