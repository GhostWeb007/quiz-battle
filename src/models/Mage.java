package models;


public class Mage extends Hero {
    private int baseDamage = 20;
    private DoubleDamageAbility doubleDamageAbility;

    public Mage(String name) {
        super(name, 80);
        this.doubleDamageAbility = new DoubleDamageAbility();
    }

    @Override
    public String getSpecialAbilityName() {
        return doubleDamageAbility.getName();
    }

    @Override
    public String getSpecialAbilityDescription() {
        return doubleDamageAbility.getDescription();
    }

    @Override
    public SpecialAbility getSpecialAbility() {
        return doubleDamageAbility;
    }

    public DoubleDamageAbility getDoubleDamageAbility() {
        return doubleDamageAbility;
    }

    public int getBaseDamage() {
        return baseDamage;
    }
}
