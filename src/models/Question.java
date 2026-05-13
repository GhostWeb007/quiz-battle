package models;

import java.util.List;

public abstract class Question {
    protected String text;
    protected int difficulty;
    protected String category;

    public Question(String text, int difficulty, String category) {
        this.text = text;
        this.difficulty = difficulty;
        this.category = category;
    }

    public abstract boolean isCorrect(String answer);
    public abstract List<String> getOptions();
    public abstract String getCorrectAnswer();

    public String getText() {
        return text;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public String getCategory() {
        return category;
    }
}