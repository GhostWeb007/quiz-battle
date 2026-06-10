package models;


public class RemoveWrongOptionAbility implements SpecialAbility {
    private boolean used = false;

    @Override
    public String getName() {
        return "Eliminar Alternativa";
    }

    @Override
    public String getDescription() {
        return "Remove uma alternativa incorreta da pergunta atual (1x por batalha).";
    }

    @Override
    public String activate(Hero user, Hero target, Battle battle) {
        used = true;

        return String.format("%s usa [%s]! Uma alternativa errada será eliminada!", user.getName(), getName());
    }

    @Override
    public boolean isAvailable() {
        return !used;
    }
}