# yuzuscore

[Jouer dans le navigateur](https://sousoulebarbu.github.io/yuzuscore/)

Un compteur pour Skull King, Harmonies et Azul, disponible en français, anglais, allemand, espagnol, italien, néerlandais, polonais et portugais. La langue peut être changée en pleine partie.

## Android

yuzuscore 1.5.0 · `com.sousoulebarbu.yuzuscore` · Android 8 ou plus récent avec une WebView à jour. La version Android intègre la page en local et ne demande aucune permission réseau. Pour conserver vos parties, installez la mise à jour sans désinstaller l’application.

Avec le JDK 17, Android SDK 35, les build-tools 35.0.0 et ANDROID_HOME configuré, lancez `./android/build.ps1` dans PowerShell pour produire un APK non signé. Les clés de signature restent hors du dépôt.

## Commencer une partie

Choisissez le jeu et le mode de comptage. Saisissez les prénoms ou touchez un nom récent pour l’ajouter. Les pastilles de couleur permettent de retrouver les joueurs dans le tableau des scores. À partir de deux joueurs, le premier joueur est tiré au sort au démarrage. Pour le désigner vous-même, touchez **Tirage au sort** et choisissez son prénom. Chaque modification est enregistrée sur cet appareil.

Pour jouer hors connexion, téléchargez index.html et ouvrez-le dans un navigateur. La copie locale, le site et l’application Android ont des historiques distincts.

## Skull King

Inscrivez les joueurs dans le sens horaire. À chaque manche, l’application affiche le donneur et la personne qui entame le premier pli. Le tour avance automatiquement à la manche suivante. Vous pouvez changer la personne qui commence en touchant son prénom. Pour une ancienne partie sans premier joueur enregistré, indiquez une fois qui commence la manche en cours.

Saisissez les paris, puis les plis remportés. Les bonus sont saisis en points. Comptez à part les plis annulés et ceux de l’automate à deux joueurs. Le nombre de cartes peut être ajusté dans « Distribution et barème » avant chaque manche. Touchez le numéro d’une manche dans le détail pour la corriger.

- Classique reprend le barème du [livret](https://media.play-in.com/pdf/rules_games/skull_king_regles_fr.pdf).
- Rascal est une variante maison. À un pli près, seule la base est divisée par deux. Les bonus sont réservés aux paris exacts.

## Harmonies

Une colonne par personne, pour 1 à 4 joueurs. En mode débutant, saisissez les quantités de paysages admissibles par hauteur. En mode avancé, entrez directement les points obtenus par catégorie. Sélectionnez la rivière ou les îles selon le plateau.

La ligne **Points des cartes** regroupe les points des cartes Animal et, si vous les utilisez, ceux des Esprits de la nature. Les anciens scores sont additionnés à la réouverture de la grille. En cas d’égalité pour la victoire, indiquez le nombre de cubes Animal posés par les joueurs concernés. Si l’égalité persiste, ils partagent la victoire. [Règles](https://latuiledejeu.com/regles/harmonies.pdf)

### Reconnaissance photo

1. Choisissez **Photo**, la face du plateau et les joueurs. Touchez le prénom de la personne dont vous voulez compter les points.
2. Pour estimer les hauteurs, photographiez en biais sous une lumière uniforme. Partez de la verticale, inclinez le téléphone de 30 à 40° et gardez le bord rectiligne du plateau en haut. Remplissez le cadre sans couper les pièces des coins.
3. Prenez la photo ou choisissez une image. L’application cherche les quatre cases d’angle et affiche directement les paysages. Vérifiez les cercles orange, puis les autres piles. Touchez une pile pour corriger son terrain ou sa hauteur.
4. Si nécessaire, touchez **Ajuster les coins** et déplacez les repères à la loupe. En vue inclinée, visez le milieu du bord inférieur de chaque pile, au contact du plateau. Pour une case vide, visez le bord inférieur de la case. En vue de dessus, visez les centres et renseignez les hauteurs masquées. Si la détection échoue, indiquez les quatre coins en commençant en haut à gauche, dans le sens horaire.
5. Appliquez les paysages puis saisissez le total des points des cartes. Vous pouvez ajuster chaque quantité dans le tableau.

La détection estime la couleur dominante des jetons et calcule les groupes adjacents, les bâtiments admissibles, les montagnes non isolées et le score de l’eau. Les ombres, reflets, cubes et décalages de perspective peuvent fausser le résultat. Les photos sont traitées en mémoire sur l’appareil, sans envoi à un serveur. Seuls les résultats sont conservés. L’accès à la caméra est facultatif.

[Résultats détaillés des essais du cadrage et de la lecture des piles](PHOTOS.md)

## Azul

Comptez les points du mur avant pénalités et les cases occupées du plancher, ou partez directement du score de la piste après pénalités. Comptez ensuite les lignes, colonnes et couleurs complètes. [Règles](https://media.play-in.com/pdf/rules_games/azul_regles_fr.pdf)

Application indépendante en HTML, CSS et JavaScript, sans dépendance ni serveur de données.

