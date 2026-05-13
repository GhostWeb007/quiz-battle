package models;

import java.util.Arrays;
import java.util.List;

public class TrueFalseQuestion extends Question {
    private boolean isTrue;

    public TrueFalseQuestion(String text, int difficulty, boolean isTrue, String category) {
        super(text, difficulty, category);
        this.isTrue = isTrue;
    }

    @Override
    public List<String> getOptions() {
        return Arrays.asList("Verdadeiro", "Falso");
    }

    @Override
    public String getCorrectAnswer() {
        return isTrue ? "Verdadeiro" : "Falso";
    }

    @Override
    public boolean isCorrect(String answer) {
        String answerClean = answer.trim().toLowerCase();
        if (isTrue) {
            return answerClean.equals("verdadeiro") || answerClean.equals("v") ||
                   answerClean.equals("true") || answerClean.equals("t");
        } else {
            return answerClean.equals("falso") || answerClean.equals("f") ||
                   answerClean.equals("false");
        }
    }
}