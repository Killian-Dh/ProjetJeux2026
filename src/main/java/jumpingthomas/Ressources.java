package jumpingthomas;

import java.awt.Font;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

// Charge les fichiers du jeu (images, sons, police) rangés dans src/main/resources.
// Maven les copie DANS le .jar : le jeu les trouve, d'où qu'on le lance.
public class Ressources {

    // Ouvre un fichier des ressources (ex : "/images/barriere.png")
    private static InputStream ouvrir(String chemin) {
        InputStream in = Ressources.class.getResourceAsStream(chemin);
        if (in == null) {
            System.out.println("Fichier introuvable dans les ressources : " + chemin);
        }
        return in;
    }

    // Une image de src/main/resources/images
    public static BufferedImage image(String nom) {
        try (InputStream in = ouvrir("/images/" + nom)) {
            if (in != null) {
                return ImageIO.read(in);
            }
        } catch (Exception ex) {
            System.out.println("Erreur de lecture : " + nom + " (" + ex.getMessage() + ")");
        }
        return new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);   // image vide : le jeu ne plante pas
    }

    // Un son de src/main/resources/sons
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