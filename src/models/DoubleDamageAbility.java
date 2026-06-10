package models;

public class DoubleDamageAbility implements SpecialAbility {
    private boolean used = false;
    private boolean active = false;

    @Override
    public String getName() {
        return "Fúria Total";
    }

    @Override
    public String getDescription() {
        return "Dobra o dano na próxima resposta correta (1x por batalha).";
    }

    @Override
    public String activate(Hero user, Hero target, Battle battle) {
        used = true;
        active = true;
        return String.format("%s usa [%s]! Próximo acerto causará o dobro de dano!", user.getName(), getName());
    }

    @Override
    public boolean isAvailable() {
        return !used;
    }

    public boolean isActive() {
        return active;
    }

    public void consume() {
        active = false;
    }
}