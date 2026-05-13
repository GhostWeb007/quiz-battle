package models;

public abstract class Hero {
    private String name;
    private int maxHp;
    private int currentHp;
    private int chanceCritico;
    private int multiplicadorCritico;

    public Hero(String name, int maxHp) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.chanceCritico = 10;
        this.multiplicadorCritico = 2;
    }

    public boolean isCritico() {
        return Math.random() * 100 < chanceCritico;
    }

    public int calcularDano(int danoBase) {
        if (isCritico()) {
            return danoBase * multiplicadorCritico;
        }
        return danoBase;
    }

    public int getChanceCritico() {
        return chanceCritico;
    }

    public void setChanceCritico(int chanceCritico) {
        this.chanceCritico = chanceCritico;
    }

    public int getMultiplicadorCritico() {
        return multiplicadorCritico;
    }

    public void setMultiplicadorCritico(int multiplicadorCritico) {
        this.multiplicadorCritico = multiplicadorCritico;
    }

    public abstract String getSpecialAbilityName();
    public abstract String getSpecialAbilityDescription();

    public boolean isAlive() {
        return currentHp > 0;
    }

    public void takeDamage(int damage) {
        currentHp = Math.max(0, currentHp - damage);
    }

    public void heal(int amount) {
        currentHp = Math.min(maxHp, currentHp + amount);
    }

    public String getHpDisplay() {
        int barLength = 20;
        int filled = (int) ((double) currentHp / maxHp * barLength);
        String bar = "#".repeat(filled) + "-".repeat(barLength - filled);
        return String.format("%s: [%s] %d/%d HP", name, bar, currentHp, maxHp);
    }

    public String getName() {
        return name;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getMaxHp() {
        return maxHp;
    }
}