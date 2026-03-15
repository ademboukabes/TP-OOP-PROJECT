package characters;

import utils.RandomUtils;

public class Sorcerer extends Character {
    private int mana;
    private int maxMana;
    private int intelligence;

    public Sorcerer(String name) {
        super(name, 100);
        this.maxMana = 80;
        this.mana = maxMana;
        this.intelligence = 25;
    }

    @Override
    public void attack(Character opponent) {
        System.out.println(name + " lance un trait magique sur " + opponent.getName() + " !");
        opponent.reduceHealth(this.intelligence / 2);
    }

    @Override
    public void takeTurn(Character opponent) {
        System.out.println("\n--- Tour de " + name + " (Sorcier) ---");
        // Le sorcier utilise une capacité s'il a du mana
        if (mana >= 20 && RandomUtils.chance(60)) {
            consumeMana(20);
            useAbility(0, opponent);
        } else {
            attack(opponent);
            regenerateMana(10);
        }
    }

    public void consumeMana(int amount) {
        this.mana -= amount;
        if (this.mana < 0) this.mana = 0;
        System.out.println(name + " consomme " + amount + " mana. Mana restant: " + mana + "/" + maxMana);
    }

    public void regenerateMana(int amount) {
        this.mana += amount;
        if (this.mana > maxMana) this.mana = maxMana;
        System.out.println(name + " régénère du mana. Mana actuel: " + mana + "/" + maxMana);
    }

    @Override
    public void levelUp() {
        super.levelUp();
        this.intelligence += 7;
        this.maxMana += 15;
        this.mana = maxMana;
        System.out.println("Intelligence -> " + intelligence + " | Mana Max -> " + maxMana);
    }

    public int getIntelligence() { return intelligence; }
    @Override
    public int getStrength() { return intelligence; }
    public int getMana() { return mana; }
}
