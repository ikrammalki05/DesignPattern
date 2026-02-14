# Rapport Technique : Optimisation via Flyweight Pattern

## Description du Projet
Système de création d'interfaces graphiques (GUI) multiplateformes.

## Analyse
* **Context** : L'application doit gérer des milliers de composants (boutons, menus) dont l'apparence dépend de l'OS.
* **Problem** : Chaque bouton créé consommait environ 100KB de données de style. Pour 5000 boutons, cela représente environ 500MB de RAM inutilement dupliqués.
* **Solution** : Application du pattern **Flyweight**.
    * L'état **intrinsèque** (le style visuel) est partagé.
    * L'état **extrinsèque** (position, label) est unique à chaque instance.
    * Une `StyleFactory` garantit l'unicité des ressources partagées.

## Résultat
La consommation mémoire passe de plusieurs centaines de mégaoctets à quelques kilo-octets pour la gestion des styles.