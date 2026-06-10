package models;


public class Warrior extends Hero {
    private int baseDamage = 15;
    private ShieldAbility shieldAbility;

    public Warrior(String name) {
        super(name, 100);
        this.shieldAbility = new ShieldAbility();
    }

    @Override
    public String getSpecialAbilityName() {
        return shieldAbility.getName();
    }

    @Override
    public String getSpecialAbilityDescription() {
        return shieldAbility.getDescription();
    }

    @Override
    public SpecialAbility getSpecialAbility() {
        return shieldAbility;
    }

    public ShieldAbility getShieldAbility() {
        return shieldAbility;
    }

    public int getBaseDamage() {
        return baseDamage;
    }
}
