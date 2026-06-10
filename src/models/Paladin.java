package models;


public class Paladin extends Hero {
    private int baseDamage = 12;
    private RemoveWrongOptionAbility removeAbility;

    public Paladin(String name) {
        super(name, 120);
        this.removeAbility = new RemoveWrongOptionAbility();
    }

    @Override
    public String getSpecialAbilityName() {
        return removeAbility.getName();
    }

    @Override
    public String getSpecialAbilityDescription() {
        return removeAbility.getDescription();
    }

    @Override
    public SpecialAbility getSpecialAbility() {
        return removeAbility;
    }

    public int getBaseDamage() {
        return baseDamage;
    }
}