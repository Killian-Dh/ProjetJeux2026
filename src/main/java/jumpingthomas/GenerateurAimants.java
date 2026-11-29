
package jumpingthomas;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Random;

public class GenerateurAimants {

    private ArrayList<Aimant> aimants = new ArrayList<>();
    private Random hasard = new Random();

    private double avantProchainAimant = 100;

    // Mise à jour des aimants à chaque image
    public boolean mettreAJour(double vitesse, int couloirJoueur) {

        boolean aimantCollecte = false;

        // Faire avancer tous les aimants
        for (Aimant aimant : aimants) {
            aimant.avancer(vitesse);

            // Vérifier si le joueur récupère un aimant
            if (aimant.toucher(couloirJoueur)) {
                aimantCollecte = true;
            }
        }

        // Supprimer les aimants collectés ou dépassés
        aimants.removeIf(aimant ->
            aimant.estCollectee() || aimant.getDistance() < -5
        );

        // Créer de nouveaux aimants
        avantProchainAimant -= vitesse;

        if (avantProchainAimant <= 0) {
            creerAimant();
            avantProchainAimant = 100 + hasard.nextInt(50);
        }

        return aimantCollecte;
    }

    // Créer un aimant dans un couloir aléatoire
    private void creerAimant() {

        int couloir = hasard.nextInt(3) - 1;

        aimants.add(new Aimant(couloir));
    }

    // Dessiner tous les aimants
    public void dessiner(Graphics g) {

        for (int i = aimants.size() - 1; i >= 0; i--) {
            aimants.get(i).dessiner(g);
        }
    }

    // Réinitialiser pour une nouvelle partie
    public void reinitialiser() {

        aimants.clear();
        avantProchainAimant = 100;
    }
}

