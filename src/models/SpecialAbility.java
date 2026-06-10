package models;


public interface SpecialAbility {
    String getName();
    String getDescription();


    String activate(Hero user, Hero target, Battle battle);


    boolean isAvailable();
}