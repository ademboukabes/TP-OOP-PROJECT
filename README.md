# MiniRPG - TP Chapitre 0 (POO)

Ce projet est une implémentation complète du TP "Mini Jeu de Rôle" pour le module OOP.

## Structure du Projet

- `src/characters/` : 
    - `Character.java` : Classe de base (abstraite) gérant le `level`, les `PV`, et un tableau fixe de `2 capacités`.
    - `Warrior.java` : Force, Résistance (réduit les dégâts reçus).
    - `Sorcerer.java` : Intelligence, Mana (consommation et régénération).
    - `Archer.java` : Précision, Agilité (chance de coup critique).
- `src/abilities/` :
    - `Ability.java` : Interface pour les actions spéciales.
    - `Heal.java` : Restaure des points de vie.
    - `PowerStrike.java` : Inflige des dégâts lourds.
- `src/utils/RandomUtils.java` : Gestion des probabilités.
- `src/DemoRPG.java` : Scénario de démonstration complet.

## Fonctionnalités Implémentées

- **Encapsulation & Robustesse** : Vérification des PV, gestion des personnages KO, limite de capacités, index invalides.
- **Héritage & Polymorphisme** : Utilisation de classes de base et redéfinition des méthodes d'attaque et de réduction de santé.
- **Évolution** : Système de `levelUp()` augmentant les statistiques du personnage.
- **Scénario Complet** : Combat de 3+ tours, utilisation de capacités, affichage lisible de l'état.

## Installation et Exécution

1. **Compilation** (depuis la racine du projet) :
   ```bash
   mkdir -p bin
   javac -d bin src/utils/RandomUtils.java src/abilities/Ability.java src/characters/Character.java src/characters/Warrior.java src/characters/Sorcerer.java src/characters/Archer.java src/abilities/Heal.java src/abilities/PowerStrike.java src/DemoRPG.java
   ```

2. **Exécution** :
   ```bash
   java -cp bin DemoRPG
   ```
