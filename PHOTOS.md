# Harmonies · essais de reconnaissance photo

## Version 1.5.0 · cadrage automatique

Les photos sont traitées sur l’appareil. La recherche combine la couleur et la forme des jetons, la grille hexagonale, la perspective et le contour du plateau. Les deux mares imprimées de la face A offrent un repère supplémentaire si le plateau est presque vide. Quand l’analyse manque de repères fiables, l’application propose un placement manuel.

Dans Chrome, au format téléphone, les 15 photos déjà utilisées pour le développement ont toutes conduit à un cadrage automatique. L’écart moyen entre les 60 repères détectés et ceux placés à la main vaut 12 % de la distance entre deux cases voisines. Le plus grand écart vaut 35 %. L’application a invité à vérifier le cadrage de cinq photos.

| Même série de 15 photos | Coins automatiques | Coins manuels de référence |
|---|---:|---:|
| Terrain correct | 324/352 | 325/352 |
| Arbre ou montagne avec terrain et hauteur corrects | 92/108 | 97/108 |

Les coins automatiques peuvent donc modifier le score. Les 15 photos ont servi au réglage du cadrage. Sur quatre autres clichés de [Ghrenassia](https://www.ghrenassia.com/avis-et-test-du-jeu-de-societe-harmonies-libellud/), trois plateaux ont été cadrés et un a nécessité un placement manuel. Le plateau visé était tout au fond d’une table où se trouvaient plusieurs plateaux. Ces quatre images incluent deux vues de dessus et des positions déjà photographiées sous d’autres angles. Le test supplémentaire porte uniquement sur le cadrage.

Le parcours depuis la caméra a été vérifié avec un flux vidéo simulé. Le temps de capture et la qualité sur téléphone physique restent à vérifier.

## Version 1.4.0 · lecture avec repères manuels

La version 1.4.0 lit correctement le terrain **et** le nombre d’étages de **46 arbres et montagnes sur 53** sur les huit photos gardées pour la validation. La version 1.3.0 en lisait 37 sur ces mêmes photos.

## Comment les résultats ont été obtenus

Les relevés proviennent de photos publiques de parties et de plateaux de démonstration. Les couleurs et les hauteurs ont été relevées à la main. Les piles dont la hauteur était trop ambiguë sont exclues du décompte des hauteurs. Une seconde lecture a corrigé une annotation sur la troisième photo de réglage. Deux angles d’une même position comptent comme deux observations, toutes deux dans le lot de réglage.

Les deux versions ont reçu les mêmes photos et les mêmes repères. Dans Chrome, chaque image a été ramenée à 1 400 pixels maximum sur son grand côté, comme dans l’application. Les quatre repères sont placés au bord inférieur des piles d’angle. Les résultats sont ceux de la première analyse, avant correction manuelle. L’application Android embarque le même calcul. Ces essais ne mesurent pas la vitesse de la caméra d’un téléphone.

## Résultats par hauteur

| Hauteur réelle | Validation 1.3.0 | Validation 1.4.0 | Ensemble 1.3.0 | Ensemble 1.4.0 |
|---|---:|---:|---:|---:|
| Un étage | 19/24 | 22/24 | 36/46 | 42/46 |
| Deux étages | 8/14 | 10/14 | 20/32 | 27/32 |
| Trois étages | 10/15 | 14/15 | 19/30 | 28/30 |
| **Total** | **37/53** | **46/53** | **75/108** | **97/108** |

Le décompte des hauteurs porte sur les arbres et les montagnes réellement présents. Sur les 352 cases annotées, le terrain seul est juste sur 325 cases en 1.4.0, contre 304 en 1.3.0. La version 1.4.0 a également proposé 15 arbres ou montagnes sur des cases d’un autre type, contre 14 auparavant. Elle en a signalé 14 en orange. Les 11 erreurs de type ou de hauteur sur les 108 arbres et montagnes réels étaient signalées, parmi 59 piles à vérifier.

### Sensibilité aux repères

Quatre nouveaux placements par photo ont été simulés en décalant aléatoirement chaque coordonnée de ±3 pixels au maximum pour une image affichée sur 340 pixels de large. Sur les huit photos de validation, la réussite passe de 139/212 à 172/212, soit environ 81 % pour la nouvelle version. Ce sont des répétitions sur les mêmes images. Quatre erreurs ont échappé au signalement orange dans cet essai.

**Conseil de prise de vue** — Cadrez un seul plateau, inclinez le téléphone de 30 à 40° depuis la verticale et gardez les quatre coins visibles. Maintenez le doigt pour ajuster les repères à la loupe. Un cube peut cacher une séparation et une case vide dans l’ombre peut ressembler à une montagne. Vérifiez le résultat avant de l’appliquer.

## Sources et résultats par photo

Les liens conduisent aux publications d’origine. Les photos ne sont pas redistribuées ici. Les colonnes indiquent le nombre d’arbres et de montagnes bien identifiés avec la bonne hauteur.

### Réglage

| Publication | 1.3.0 | 1.4.0 |
|---|---:|---:|
| [Misut Meeple · semaine 19 de 2024](https://misutmeeple.com/2024/05/cronicas-jugonas-semana-19-del-2024-06-05-12-05/) | 7/9 | 9/9 |
| [Misut Meeple · semaine 17 de 2024](https://misutmeeple.com/2024/04/cronicas-jugonas-semana-17-del-2024-22-04-28-04/) | 5/6 | 6/6 |
| [Misut Meeple · semaine 18 de 2024](https://misutmeeple.com/2024/05/cronicas-jugonas-semana-18-del-2024-29-04-05-05/) | 8/9 | 8/9 |
| [Misut Meeple · semaine 38 de 2025](https://misutmeeple.com/2025/09/cronicas-jugonas-semana-38-del-2025-15-09-21-09/) | 3/8 | 8/8 |
| [Ghrenassia](https://www.ghrenassia.com/avis-et-test-du-jeu-de-societe-harmonies-libellud/) | 3/7 | 5/7 |
| [Mr Boardgames · vue inclinée](https://mr-boardgames.com/test-avis/harmonies/) | 5/8 | 7/8 |
| [Mr Boardgames · vue rasante](https://mr-boardgames.com/test-avis/harmonies/) | 7/8 | 8/8 |
| **Total** | **38/55** | **51/55** |

### Validation sur images tenues à l’écart du réglage

| Publication | 1.3.0 | 1.4.0 |
|---|---:|---:|
| [Board Game Breakdown · première vue](https://boardgamebreakdown.com/harmonies-review/) | 5/6 | 6/6 |
| [Board Game Quest · face B, coin coupé](https://www.boardgamequest.com/harmonies-review/) | 1/2 | 2/2 |
| [Board Game Shots · coin coupé](https://boardgameshots.com/2024/06/12/harmonies-board-game-review/) | 5/7 | 7/7 |
| [Board Game Quest · face A](https://www.boardgamequest.com/harmonies-review/) | 2/4 | 3/4 |
| [Roll to Review](https://rolltoreview.com/harmonies-board-game-review/) | 3/8 | 7/8 |
| [Board Game Breakdown · deuxième vue](https://boardgamebreakdown.com/harmonies-review/) | 2/4 | 3/4 |
| [Brettspielelust](https://www.brettspielelust.de/spiele/spieletests/harmonies/) | 11/12 | 11/12 |
| [Spiele Akademie · petit plateau au centre](https://www.spiele-akademie.de/harmonies/) | 8/10 | 7/10 |
| **Total** | **37/53** | **46/53** |

Le petit plateau de Spiele Akademie perd une lecture correcte. Dans ce cas, rapprocher le téléphone aide à distinguer les couches. Ce petit échantillon ne permet pas de garantir un score complet sans vérification. Les cartes restent à compter séparément.
