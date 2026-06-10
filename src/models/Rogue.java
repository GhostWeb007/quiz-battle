package models;


public class Rogue extends Hero {
    private int baseDamage = 18;
    private HealAbility healAbility;

    public Rogue(String name) {
        super(name, 90);
        this.healAbility = new HealAbility();
    }

    @Override
    public String getSpecialAbilityName() {
        return healAbility.getName();
    }

    @Override
    public String getSpecialAbilityDescription() {
        return healAbility.getDescription();
    }

    @Override
    public SpecialAbility getSpecialAbility() {
        return healAbility;
    }

    public int getBaseDamage() {
        return baseDamage;
    }
}
