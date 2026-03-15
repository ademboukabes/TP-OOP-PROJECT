package characters;

import utils.RandomUtils;

public class Archer extends Character {
    private int precision;
    private int agility;

    public Archer(String name) {
        super(name, 120);
        this.precision = 30; // Correspond à la chance de coup critique
        this.agility = 15;
    }

    @Override
    public void attack(Character opponent) {
        System.out.println(name + " tire une flèche vers " + opponent.getName() + " !");
        int baseDamage = agility + (precision / 5);
        
        if (RandomUtils.chance(precision)) {
            System.out.println("COUP PRÉCIS ! Les dégâts sont doublés.");
            baseDamage *= 2;
        }
        
        opponent.reduceHealth(baseDamage);
    }

    @Override
    public void takeTurn(Character opponent) {
        System.out.println("\n--- Tour de " + name + " (Archer) ---");
        if (RandomUtils.chance(40)) {
            useAbility(0, opponent);
        } else {
            attack(opponent);
        }
    }

    @Override
    public void levelUp() {
        super.levelUp();
        this.precision += 5;
        this.agility += 4;
        System.out.println("Précision -> " + precision + " | Agilité -> " + agility);
    }
}
