package models;


public class HealAbility implements SpecialAbility {
    private static final int HEAL_AMOUNT = 30;
    private boolean used = false;

    @Override
    public String getName() {
        return "Cura Divina";
    }

    @Override
    public String getDescription() {
        return "Recupera " + HEAL_AMOUNT + " HP imediatamente (1x por batalha).";
    }

    @Override
    public String activate(Hero user, Hero target, Battle battle) {
        used = true;
        user.heal(HEAL_AMOUNT);
        return String.format("%s usa [%s]! Recuperou %d HP! HP atual: %d",
                user.getName(), getName(), HEAL_AMOUNT, user.getCurrentHp());
    }

    @Override
    public boolean isAvailable() {
        return !used;
    }
}