package quizgrading;

import java.util.Arrays;

public class QuizGrader {

    public QuizResult gradeQuiz(Question[] questions, int[] studentAnswers) {
        if (questions == null || studentAnswers == null) {
            throw new IllegalArgumentException("Questions and answers are required.");
        }

        if (questions.length == 0) {
            throw new IllegalArgumentException("The quiz must have at least one question.");
        }

        if (questions.length != studentAnswers.length) {
            throw new IllegalArgumentException("Every question must have one answer.");
        }

        int score = 0;
        int missedCount = 0;
        Question[] missedQuestions = new Question[questions.length];

        for (int i = 0; i < questions.length; i++) {
            Question question = questions[i];

            if (question == null) {
                throw new IllegalArgumentException("A quiz question is missing.");
            }

            int correctAnswer = question.getCorrectAnswer();
            int studentAnswer = studentAnswers[i];

            if (correctAnswer < 0 || correctAnswer > 3) {
                throw new IllegalArgumentException("The correct answer must be from 0 to 3.");
            }

            if (studentAnswer < 0 || studentAnswer > 3) {
                throw new IllegalArgumentException("The student answer must be from 0 to 3.");
            }

            if (studentAnswer == correctAnswer) {
                score++;
            } else {
                missedQuestions[missedCount] = question;
                missedCount++;
            }
        }

       
        Question[] missed = Arrays.copyOf(missedQuestions, missedCount);
        return new QuizResult(score, questions.length, missed);
    }
}

class Question {
    private final String text;
    private final int correctAnswer;

    public Question(String text, int correctAnswer) {
        this.text = text;
        this.correctAnswer = correctAnswer;
    }

    public String getText() {
        return text;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
}

class QuizResult {
    private final int score;
    private final int totalQuestions;
    private final Question[] missedQuestions;

    public QuizResult(int score, int totalQuestions, Question[] missedQuestions) {
        if (totalQuestions <= 0 || score < 0 || score > totalQuestions) {
            throw new IllegalArgumentException("Invalid quiz score or total.");
        }

        this.score = score;
        this.totalQuestions = totalQuestions;
        this.missedQuestions = missedQuestions.clone();
    }

    public int getScore() {
        return score;
    }

    public Question[] getMissedQuestions() {
        return missedQuestions.clone();
    }

    public double getPercentage() {
        return score * 100.0 / totalQuestions;
    }

    public String getLetterGrade() {
        double percentage = getPercentage();

        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 85) {
            return "B+";
        } else if (percentage >= 80) {
            return "B";
        } else if (percentage >= 75) {
            return "C+";
        } else if (percentage >= 70) {
            return "C";
        } else if (percentage >= 65) {
            return "D+";
        } else if (percentage >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}