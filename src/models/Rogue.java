package models;

public class Rogue extends Hero {
    private int baseDamage = 18;

    public Rogue(String name) {
        super(name, 90);
    }

    @Override
    public String getSpecialAbilityName() {
        return "Golpe nas Costas";
    }

    @Override
    public String getSpecialAbilityDescription() {
        return "Causa dano ao adversário ao acertar perguntas";
    }

    public int getBaseDamage() {
        return baseDamage;
    }
}