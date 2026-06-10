package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class TimedMultipleChoiceQuestion extends Question implements TimedQuestion {
    private List<String> options;
    private String correctOption;
    private int timeLimitSeconds;

    public TimedMultipleChoiceQuestion(String text, int difficulty, List<String> options,
                                       String correctOption, String category, int timeLimitSeconds) {
        super(text, difficulty, category);
        this.options = new ArrayList<>(options);
        this.correctOption = correctOption;
        this.timeLimitSeconds = timeLimitSeconds;
        Collections.shuffle(this.options);
    }

    @Override
    public int getTimeLimit() {
        return timeLimitSeconds;
    }

    @Override
    public boolean answeredInTime(long elapsedMillis) {
        return elapsedMillis <= timeLimitSeconds * 1000L;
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