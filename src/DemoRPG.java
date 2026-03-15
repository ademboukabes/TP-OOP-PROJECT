import characters.Warrior;
import characters.Sorcerer;
import characters.Archer;
import characters.Character;
import abilities.Heal;
import abilities.PowerStrike;

public class DemoRPG {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   DÉMONSTRATION MINI RPG - TP CHAPITRE 0  ");
        System.out.println("===========================================\n");

        // 1. Création des personnages
        Character aragorn = new Warrior("Aragorn");
        Character gandalf = new Sorcerer("Gandalf");
        Character legolas = new Archer("Legolas");

        // 2. Attribution des capacités
        aragorn.addAbility(new PowerStrike());
        gandalf.addAbility(new Heal());
        
        // Test robustesse: ajout trop de capacités
        System.out.println("\n--- Test Robustesse: Limite de capacités ---");
        aragorn.addAbility(new Heal()); // 2ème
        aragorn.addAbility(new PowerStrike()); // 3ème (doit échouer)

        // 3. Affichage de l'état initial
        System.out.println("\n--- État Initial des Combattants ---");
        aragorn.displayStatus();
        gandalf.displayStatus();

        // 4. Scénario de combat (Gandalf vs Aragorn)
        System.out.println("\n--- DÉBUT DU COMBAT ---");
        
        int turn = 1;
        while (aragorn.isAlive() && gandalf.isAlive() && turn <= 10) {
            System.out.println("\n>> TOUR " + turn);
            
            // Tour d'Aragorn
            aragorn.takeTurn(gandalf);
            if (!gandalf.isAlive()) break;

            // Tour de Gandalf
            gandalf.takeTurn(aragorn);
            if (!aragorn.isAlive()) break;

            turn++;
        }

        // 5. Affichage du résultat et Évolution
        System.out.println("\n--- FIN DU COMBAT ---");
        if (aragorn.isAlive()) {
            System.out.println("Vainqueur: " + aragorn.getName());
            aragorn.displayStatus();
            System.out.println("\n--- Évolution du vainqueur ---");
            aragorn.levelUp();
            aragorn.displayStatus();
        } else {
            System.out.println("Vainqueur: " + gandalf.getName());
            gandalf.displayStatus();
            System.out.println("\n--- Évolution du vainqueur ---");
            gandalf.levelUp();
            gandalf.displayStatus();
        }

        // 6. Test robustesse: Action avec personnage KO
        System.out.println("\n--- Test Robustesse: Personnage KO ---");
        if (!gandalf.isAlive()) {
            gandalf.takeTurn(aragorn);
        } else {
            aragorn.takeTurn(gandalf);
        }

        // 7. Test robustesse: Capacité inexistante
        System.out.println("\n--- Test Robustesse: Capacité Inexistante (index 5) ---");
        legolas.useAbility(5, aragorn);

        System.out.println("\n===========================================");
        System.out.println("         FIN DE LA DÉMONSTRATION           ");
        System.out.println("===========================================");
    }
}
