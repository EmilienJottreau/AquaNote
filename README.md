
# AquaNote

AquaNote est une application android que j'ai créé dans le but de compter les entrées restantes sur ma carte.
Elle indique aussi un historique des séance. On peut retrouver :
- La date
- Le temps passé sur place
- La distance
- L'allure

## Allure

Le calcul de l'allure est particulier, pour avoir une valeur réaliste, voici la formule utilisée

```python

tempsVestiaire = 15
tempsPause = 1.5 * distance # 1,5 minute de pause tous les kilometres

allure = max(temps - tempsVestiaire - tempsPause, 0) / (distance*10)
```

## Rendu

Voici les 3 onglets que l'on peut retrouver sur l'application

![Onglets](asset/onglets.png)

## Utilisation

1. Lors de l'entrée a la piscine appuyer sur "Démarrer la séance"
   - une notification apparait, elle permet de revenir sur l'application, elle indique aussi le temps passé
   - Une entrée est retirée
2. A la fin de la séance il faut indiquer le nombre de km parcourus
   - Une séance est rajoutée dans l'onglet historique

Il est possible de rectifier le nombre d'entrée restante avec l'onglet entrées

# TODO

- Extraire les données historique dans un fichier
- Importer les données extraites