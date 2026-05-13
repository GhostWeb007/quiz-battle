package models;

public class Warrior extends Hero {
    private int baseDamage = 15;

    public Warrior(String name) {
        super(name, 100);
    }

    @Override
    public String getSpecialAbilityName() {
        return "Golpe Poderoso";
    }

    @Override
    public String getSpecialAbilityDescription() {
        return "Causa dano ao adversário ao acertar perguntas";
    }

    public int getBaseDamage() {
        return baseDamage;
    }
}