package models;

import java.util.Arrays;
import java.util.List;


public class FillInBlankQuestion extends Question implements HintProvider {
    private String correctAnswer;
    private String hint;

    public FillInBlankQuestion(String text, int difficulty, String correctAnswer,
                               String hint, String category) {
        super(text, difficulty, category);
        this.correctAnswer = correctAnswer;
        this.hint = hint;
    }

    @Override
    public boolean isCorrect(String answer) {
        return answer.trim().equalsIgnoreCase(correctAnswer.trim());
    }

    @Override
    public List<String> getOptions() {
        // Pergunta aberta — sem alternativas fixas
        return Arrays.asList();
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    @Override
    public String getHint() {
        return hint;
    }
}