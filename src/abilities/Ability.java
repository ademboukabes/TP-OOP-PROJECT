package abilities;

import characters.Character;

public interface Ability {
    String getName();
    String getDescription();
    void execute(Character caster, Character target);
}
