# yuzuscore

[Jouer dans le navigateur](https://sousoulebarbu.github.io/yuzuscore/)

Un compteur pour Skull King, Harmonies et Azul, disponible en français, anglais, allemand, espagnol, italien, néerlandais, polonais et portugais. La langue peut être changée en pleine partie.

## Android

yuzuscore 1.1.0 · `com.sousoulebarbu.yuzuscore` · Android 8 ou plus récent. La version Android intègre la page en local et ne demande aucune permission réseau. Pour conserver vos parties, installez la mise à jour sans désinstaller l’application.

Avec le JDK 17, Android SDK 35, les build-tools 35.0.0 et ANDROID_HOME configuré, lancez `./android/build.ps1` dans PowerShell pour produire un APK non signé. Les clés de signature restent hors du dépôt.

## Commencer une partie

Choisissez le jeu et le mode de comptage. Saisissez les prénoms ou touchez un nom récent pour l’ajouter. Les pastilles de couleur permettent de retrouver les joueurs dans le tableau des scores. Chaque modification est enregistrée sur cet appareil.

Pour jouer hors connexion, téléchargez index.html et ouvrez-le dans un navigateur. La copie locale, le site et l’application Android ont des historiques distincts.

## Skull King

Saisissez les paris, puis les plis remportés. Les bonus sont saisis en points. Comptez à part les plis annulés et ceux de l’automate à deux joueurs. Le nombre de cartes peut être ajusté dans « Distribution et barème » avant chaque manche. Touchez le numéro d’une manche dans le détail pour la corriger.

- Classique reprend le barème du [livret](https://media.play-in.com/pdf/rules_games/skull_king_regles_fr.pdf).
- Rascal est une variante maison. À un pli près, seule la base est divisée par deux. Les bonus sont réservés aux paris exacts.

## Harmonies

Une colonne par personne, pour 1 à 4 joueurs. En mode débutant, saisissez les quantités de paysages admissibles par hauteur, puis les points des cartes. En mode avancé, entrez directement les points obtenus par catégorie. Sélectionnez la rivière ou les îles selon le plateau. Les cubes Animal servent au départage. [Règles](https://cdn.svc.asmodee.net/production-libellud/uploads/2024/12/HARMONIES_Rules_FR.pdf)

## Azul

Comptez les points du mur avant pénalités et les cases occupées du plancher, ou partez directement du score de la piste après pénalités. Comptez ensuite les lignes, colonnes et couleurs complètes. [Règles](https://media.play-in.com/pdf/rules_games/azul_regles_fr.pdf)

Application indépendante en HTML, CSS et JavaScript, sans dépendance ni serveur de données.

