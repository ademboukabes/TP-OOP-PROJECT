package abilities;

import characters.Character;

public class PowerStrike implements Ability {
    @Override
    public String getName() { return "Frappe Puissante"; }

    @Override
    public String getDescription() { return "Inflige le double des dégâts normaux."; }

    @Override
    public void execute(Character caster, Character target) {
        System.out.println(caster.getName() + " utilise " + getName() + " !");
        int damage = (caster.getStrength() * 2) - target.getDefense();
        damage = Math.max(0, damage);
        target.reduceHealth(damage);
    }
}
