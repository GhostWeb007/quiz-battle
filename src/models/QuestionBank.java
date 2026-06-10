package models;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class QuestionBank {
    private List<Question> questions;
    private Random random;

    public QuestionBank() {
        this.questions = new ArrayList<>();
        this.random = new Random();
        loadDefaultQuestions();
    }

    private void loadDefaultQuestions() {

        questions.add(new MultipleChoiceQuestion(
            "Qual é a capital do Brasil?", 1,
            Arrays.asList("São Paulo", "Rio de Janeiro", "Brasília", "Belo Horizonte"),
            "Brasília", "Geografia"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Qual planeta é conhecido como o Planeta Vermelho?", 1,
            Arrays.asList("Vênus", "Marte", "Júpiter", "Saturno"),
            "Marte", "Astronomia"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Quem pintou a Mona Lisa?", 1,
            Arrays.asList("Van Gogh", "Picasso", "Leonardo da Vinci", "Michelangelo"),
            "Leonardo da Vinci", "Arte"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Qual elemento químico tem o símbolo 'O'?", 1,
            Arrays.asList("Ouro", "Oxigênio", "Ósmio", "Oganessônio"),
            "Oxigênio", "Química"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Quem escreveu 'Romeu e Julieta'?", 1,
            Arrays.asList("Charles Dickens", "William Shakespeare", "Jane Austen", "Mark Twain"),
            "William Shakespeare", "Literatura"
        ));


        questions.add(new MultipleChoiceQuestion(
            "Qual é o maior oceano do mundo?", 2,
            Arrays.asList("Atlântico", "Índico", "Pacífico", "Ártico"),
            "Pacífico", "Geografia"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Em que ano começou a Segunda Guerra Mundial?", 2,
            Arrays.asList("1935", "1939", "1941", "1945"),
            "1939", "História"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Qual é o menor país do mundo?", 2,
            Arrays.asList("Mônaco", "San Marino", "Vaticano", "Liechtenstein"),
            "Vaticano", "Geografia"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Quantos cromossomos tem uma célula humana normal?", 2,
            Arrays.asList("23", "44", "46", "48"),
            "46", "Biologia"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Qual é a fórmula química da água?", 2,
            Arrays.asList("H2O2", "HO", "H2O", "H3O"),
            "H2O", "Química"
        ));


        questions.add(new MultipleChoiceQuestion(
            "Em que ano Gagarin foi o primeiro humano ao espaço?", 3,
            Arrays.asList("1957", "1961", "1963", "1969"),
            "1961", "História"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Qual é o nome do processo pelo qual as plantas produzem alimento?", 3,
            Arrays.asList("Respiração celular", "Fotossíntese", "Fermentação", "Osmose"),
            "Fotossíntese", "Biologia"
        ));
        questions.add(new MultipleChoiceQuestion(
            "Quem desenvolveu a teoria da relatividade geral?", 3,
            Arrays.asList("Isaac Newton", "Niels Bohr", "Albert Einstein", "Max Planck"),
            "Albert Einstein", "Física"
        ));


        questions.add(new TrueFalseQuestion("A Terra é plana.", 1, false, "Ciência"));
        questions.add(new TrueFalseQuestion("A água ferve a 100°C ao nível do mar.", 1, true, "Física"));
        questions.add(new TrueFalseQuestion("O sol é uma estrela.", 1, true, "Astronomia"));
        questions.add(new TrueFalseQuestion("A velocidade da luz é maior que a do som.", 1, true, "Física"));
        questions.add(new TrueFalseQuestion(
            "O Brasil faz fronteira com todos os países da América do Sul.", 2, true, "Geografia"
        ));
        questions.add(new TrueFalseQuestion(
            "Python é uma linguagem de programação compilada.", 2, false, "Informática"
        ));
        questions.add(new TrueFalseQuestion(
            "Existem 8 planetas no sistema solar.", 2, true, "Astronomia"
        ));
        questions.add(new TrueFalseQuestion(
            "O DNA é formado por uma simples fita.", 3, false, "Biologia"
        ));
        questions.add(new TrueFalseQuestion(
            "A lua possui atmosfera significativa.", 3, false, "Astronomia"
        ));


        questions.add(new FillInBlankQuestion(
            "Complete: O maior planeta do sistema solar é ___.", 1,
            "Júpiter", "Dica: começa com 'J'", "Astronomia"
        ));
        questions.add(new FillInBlankQuestion(
            "Complete: A capital da França é ___.", 1,
            "Paris", "Dica: cidade da Torre Eiffel", "Geografia"
        ));
        questions.add(new FillInBlankQuestion(
            "Complete: O elemento com símbolo 'Au' na tabela periódica é ___.", 2,
            "Ouro", "Dica: metal precioso amarelo", "Química"
        ));
        questions.add(new FillInBlankQuestion(
            "Complete: O teorema de ___ afirma que a² + b² = c² em triângulos retângulos.", 2,
            "Pitágoras", "Dica: filósofo grego", "Matemática"
        ));
        questions.add(new FillInBlankQuestion(
            "Complete: O processo de divisão celular que gera gametas é chamado de ___.", 3,
            "Meiose", "Dica: produz células com metade dos cromossomos", "Biologia"
        ));


        questions.add(new TimedMultipleChoiceQuestion(
            "⏱ [TEMPO: 15s] Quantos lados tem um hexágono?", 1,
            Arrays.asList("5", "6", "7", "8"),
            "6", "Matemática", 15
        ));
        questions.add(new TimedMultipleChoiceQuestion(
            "⏱ [TEMPO: 15s] Qual é a cor resultante de misturar azul e amarelo?", 1,
            Arrays.asList("Roxo", "Verde", "Laranja", "Marrom"),
            "Verde", "Arte", 15
        ));
        questions.add(new TimedMultipleChoiceQuestion(
            "⏱ [TEMPO: 10s] Quanto é 12 × 12?", 2,
            Arrays.asList("132", "144", "124", "148"),
            "144", "Matemática", 10
        ));
        questions.add(new TimedMultipleChoiceQuestion(
            "⏱ [TEMPO: 10s] Qual linguagem usa a JVM como plataforma de execução?", 2,
            Arrays.asList("Python", "C++", "Java", "Go"),
            "Java", "Informática", 10
        ));
        questions.add(new TimedMultipleChoiceQuestion(
            "⏱ [TEMPO: 8s] Qual é a raiz quadrada de 144?", 3,
            Arrays.asList("11", "12", "13", "14"),
            "12", "Matemática", 8
        ));
    }

    public Question getRandomQuestion() {
        return questions.get(random.nextInt(questions.size()));
    }

    public Question getQuestionByDifficulty(int difficulty) {
        List<Question> filtered = new ArrayList<>();
        for (Question q : questions) {
            if (q.getDifficulty() == difficulty) filtered.add(q);
        }
        if (filtered.isEmpty()) return getRandomQuestion();
        return filtered.get(random.nextInt(filtered.size()));
    }

    public int getQuestionCount() {
        return questions.size();
    }
}
