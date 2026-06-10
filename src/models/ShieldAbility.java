package models;


public class ShieldAbility implements SpecialAbility {
    private boolean used = false;
    private boolean active = false;

    @Override
    public String getName() {
        return "Escudo Mágico";
    }

    @Override
    public String getDescription() {
        return "Bloqueia o próximo dano recebido (erro ou contra-ataque) (1x por batalha).";
    }

    @Override
    public String activate(Hero user, Hero target, Battle battle) {
        used = true;
        active = true;
        return String.format("%s usa [%s]! O próximo dano recebido será bloqueado!", user.getName(), getName());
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