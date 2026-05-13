package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MultipleChoiceQuestion extends Question {
    private List<String> options;
    private String correctOption;

    public MultipleChoiceQuestion(String text, int difficulty, List<String> options,
                                  String correctOption, String category) {
        super(text, difficulty, category);
        this.options = new ArrayList<>(options);
        this.correctOption = correctOption;
        shuffleOptions();
    }

    public void shuffleOptions() {
        Collections.shuffle(options);
    }

    @Override
    public List<String> getOptions() {
        return new ArrayList<>(options);
    }

    @Override
    public String getCorrectAnswer() {
        return correctOption;
    }

    @Override
    public boolean isCorrect(String answer) {
        return answer.trim().equalsIgnoreCase(correctOption.trim());
    }
}