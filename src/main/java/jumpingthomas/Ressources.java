package jumpingthomas;

import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Transparency;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.HashMap;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;


public class Ressources {

    private static final HashMap<String, BufferedImage> CACHE = new HashMap<>();

    private static InputStream ouvrir(String chemin) {
        InputStream in = Ressources.class.getResourceAsStream(chemin);
        if (in == null) {
            System.out.println("Fichier introuvable dans les ressources : " + chemin);
        }
        return in;
    }

    public static BufferedImage image(String nom) {
        BufferedImage deja = CACHE.get(nom);
        if (deja != null) {
            return deja;                       // déjà chargée : on la redonne tout de suite
        }
        BufferedImage img = lire(nom);
        img = rendreRapide(img);
        CACHE.put(nom, img);                   // on la garde pour les prochaines fois
        return img;
    }

    private static BufferedImage lire(String nom) {
        try (InputStream in = ouvrir("/images/" + nom)) {
            if (in != null) {
                return ImageIO.read(in);
            }
        } catch (Exception ex) {
            System.out.println("Erreur de lecture : " + nom + " (" + ex.getMessage() + ")");
        }
        return new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);   // image vide : le jeu ne plante pas
    }

    // Convertit l'image dans le format préféré de l'écran : elle se dessine beaucoup plus vite
    private static BufferedImage rendreRapide(BufferedImage img) {
        try {
            BufferedImage rapide = GraphicsEnvironment.getLocalGraphicsEnvironment()
                    .getDefaultScreenDevice().getDefaultConfiguration()
                    .createCompatibleImage(img.getWidth(), img.getHeight(), Transparency.TRANSLUCENT);
            Graphics2D g = rapide.createGraphics();
            g.drawImage(img, 0, 0, null);
            g.dispose();
            return rapide;
        } catch (Exception ex) {
            return img;   // pas d'écran (cas rare) : on garde l'image telle quelle
        }
    }

    // Un son de src/main/resources/sons
    // (le BufferedInputStream est obligatoire pour lire un son depuis un .jar)
    public static AudioInputStream son(String nom) throws Exception {
        return AudioSystem.getAudioInputStream(new BufferedInputStream(ouvrir("/sons/" + nom)));
    }

    // Une police de src/main/resources/polices
    public static Font police(String nom) throws Exception {
        try (InputStream in = ouvrir("/polices/" + nom)) {
            return Font.createFont(Font.TRUETYPE_FONT, in);
        }
    }
}