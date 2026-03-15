package characters;

import utils.RandomUtils;

public class Warrior extends Character {
    private int strength;
    private int resistance;

    public Warrior(String name) {
        super(name, 150);
        this.strength = 20;
        this.resistance = 5;
    }

    @Override
    public void attack(Character opponent) {
        System.out.println(name + " assène un coup puissant à " + opponent.getName() + " !");
        opponent.reduceHealth(this.strength);
    }

    @Override
    public void reduceHealth(int amount) {
        int reducedAmount = Math.max(0, amount - resistance);
        System.out.println(name + " bloque une partie des dégâts grâce à sa résistance (-" + resistance + ").");
        super.reduceHealth(reducedAmount);
    }

    @Override
    public void takeTurn(Character opponent) {
        System.out.println("\n--- Tour de " + name + " (Guerrier) ---");
        // Priorité à l'attaque normale ou capacité selon l'IA simple
        if (RandomUtils.chance(30)) {
            useAbility(0, opponent);
        } else {
            attack(opponent);
        }
    }

    @Override
    public void levelUp() {
        super.levelUp();
        this.strength += 5;
        this.resistance += 2;
        System.out.println("Force -> " + strength + " | Résistance -> " + resistance);
    }

    public int getStrength() { return strength; }
    @Override
    public int getDefense() { return resistance; }
}
