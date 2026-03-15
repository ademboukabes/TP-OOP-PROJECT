package abilities;

import characters.Character;

public class Heal implements Ability {
    @Override
    public String getName() { return "Soin"; }

    @Override
    public String getDescription() { return "Restaure 30 points de vie."; }

    @Override
    public void execute(Character caster, Character target) {
        System.out.println(caster.getName() + " utilise " + getName() + ".");
        caster.heal(30);
    }
}
