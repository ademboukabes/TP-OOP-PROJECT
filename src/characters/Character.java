package characters;

import abilities.Ability;

public abstract class Character {
    protected String name;
    protected int level;
    protected int health;
    protected int maxHealth;
    protected Ability[] abilities;

    public Character(String name, int maxHealth) {
        if (maxHealth <= 0) {
            System.out.println("Erreur: Les PV max doivent être > 0. Valeur par défaut mise à 100.");
            this.maxHealth = 100;
        } else {
            this.maxHealth = maxHealth;
        }
        this.name = name;
        this.health = this.maxHealth;
        this.level = 1;
        this.abilities = new Ability[2];
    }

    public abstract void takeTurn(Character opponent);

    public abstract void attack(Character opponent);

    public void reduceHealth(int amount) {
        if (amount < 0) amount = 0;
        this.health -= amount;
        if (this.health < 0) this.health = 0;
        System.out.println(this.name + " subit " + amount + " dégâts. PV restants: " + this.health + "/" + this.maxHealth);
    }

    public void heal(int amount) {
        if (this.health == 0) {
            System.out.println(this.name + " est KO et ne peut pas être soigné !");
            return;
        }
        if (amount < 0) amount = 0;
        this.health += amount;
        if (this.health > maxHealth) this.health = maxHealth;
        System.out.println(this.name + " récupère " + amount + " PV. PV actuels: " + this.health + "/" + this.maxHealth);
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    public void levelUp() {
        this.level++;
        this.maxHealth += 10;
        this.health = maxHealth;
        System.out.println(this.name + " monte au niveau " + this.level + " ! PV augmentés et restaurés.");
    }

    public boolean addAbility(Ability ability) {
        for (int i = 0; i < abilities.length; i++) {
            if (abilities[i] == null) {
                abilities[i] = ability;
                System.out.println("Capacité '" + ability.getName() + "' ajoutée à " + this.name + ".");
                return true;
            }
        }
        System.out.println("Impossible d'ajouter '" + ability.getName() + "': " + this.name + " a déjà 2 capacités.");
        return false;
    }

    public void useAbility(int index, Character target) {
        if (!isAlive()) {
            System.out.println(this.name + " est KO et ne peut pas agir !");
            return;
        }
        if (index < 0 || index >= abilities.length || abilities[index] == null) {
            System.out.println("Action impossible: Aucune capacité à l'emplacement " + index + ".");
            return;
        }
        abilities[index].execute(this, target);
    }

    public void displayStatus() {
        System.out.println("[" + name + " | Niv: " + level + " | PV: " + health + "/" + maxHealth + "]");
        System.out.print("Capacités: ");
        for (int i = 0; i < abilities.length; i++) {
            System.out.print((i + 1) + ". " + (abilities[i] != null ? abilities[i].getName() : "Vide") + " | ");
        }
        System.out.println();
    }

    // Getters par défaut (peuvent être redéfinis par les rôles)
    public int getStrength() { return 0; }
    public int getDefense() { return 0; }
    
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getLevel() { return level; }
}
