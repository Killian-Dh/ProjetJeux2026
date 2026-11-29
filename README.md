# Jumping Thomas

Jeu de course sans fin en fausse 3D, réalisé en Java (Swing) dans le cadre du projet de jeu 2026.
Le cycliste avance tout seul sur une route à trois couloirs : il faut esquiver les obstacles le plus longtemps possible.

## Lancer le jeu

**Prérequis : Java 21 ou plus** (`java -version` pour vérifier).

### Avec le fichier .jar (Release)
Télécharger `JumpingThomas.jar` dans l'onglet *Releases*, puis dans un terminal :
```
java -jar JumpingThomas.jar
```

### Depuis le code source
```
git clone https://github.com/Killian-Dh/ProjetJeux2026
cd ProjetJeux2026
```
Construire le jar (Maven est téléchargé automatiquement par le Maven Wrapper) :
- Windows : `.\mvnw.cmd package`
- Mac / Linux : `./mvnw package`

Puis lancer :
```
java -jar target/JumpingThomas.jar
```

## Commandes
| Touche | Action |
|---|---|
| ← → | Changer de couloir |
| ↑ | Sauter (barrières basses, trous) |
| ↓ | Glisser (sous les pigeons) |
| Entrée | Rejouer après un game over |

## Fonctionnalités
- Route en fausse 3D sur trois couloirs, vitesse qui augmente
- Trois types d'obstacles : barrière basse ou trou (sauter), barrière haute (changer de couloir), pigeon (glisser)
- Score, record, pièces à ramasser et portefeuille
- Menu, paramètres (volume des sons et de la musique), personnalisation (vélo ou moto)
- Animation de défaite et récapitulatif de partie
- Exécutable Maven autonome (images, sons et police inclus dans le jar)

## Organisation du code
| Classe | Rôle |
|---|---|
| `Main` | Crée la fenêtre, le menu et le jeu |
| `Game` | Boucle de jeu (Timer), états MENU / JEU / GAME_OVER, affichage |
| `MenuPrincipal` | Menu, paramètres, personnalisation |
| `characterController` | Gestion du clavier |
| `GenerateurObstacles` / `Obstacle` | Création des vagues d'obstacles, collisions |
| `GenerateurPieces` / `Coin` | Pièces à collecter |
| `RouteRenderer` | Décor et route animée |
| `Perspective` | Calculs de la fausse 3D |
| `Son` | Musiques et bruitages |
| `Ressources` | Chargement des images, sons et police depuis le jar |

## Équipe
| Membre | Rôle principal |
|---|---|
| Killian | Obstacles, fausse 3D, collisions, game over, score, menu, intégration Git, Maven |
| Lorenzo | Personnage et animations, sprites, visuels des menus, sons, paramètres, personnalisation |
| Thomas | Route et décor |
| Houda | Pièces à collecter et aimant |

Méthode : backlog en 3 sprints, une branche par fonctionnalité, fusion dans `main` par Pull Request.

## Utilisation de l'IA
à completer ! 
