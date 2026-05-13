package models;

public class Mage extends Hero {
    private int baseDamage = 20;

    public Mage(String name) {
        super(name, 80);
    }

    @Override
    public String getSpecialAbilityName() {
        return "Bola de Fogo";
    }

    @Override
    public String getSpecialAbilityDescription() {
        return "Causa dano ao adversário ao acertar perguntas";
    }

    public int getBaseDamage() {
        return baseDamage;
    }
}