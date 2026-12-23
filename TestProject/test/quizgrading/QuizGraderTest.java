package quizgrading;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

public class QuizGraderTest {

    private final QuizGrader grader = new QuizGrader();

    private final Question first = new Question("Question 1", 0);
    private final Question second = new Question("Question 2", 2);
    private final Question third = new Question("Question 3", 1);

    private final Question[] questions = {first, second, third};

    @Test
    public void allAnswersCorrect() {
        QuizResult result = grader.gradeQuiz(questions, new int[]{0, 2, 1});

        assertEquals(3, result.getScore());
        assertArrayEquals(new Question[0], result.getMissedQuestions());
    }

    @Test
    public void allAnswersWrong() {
        QuizResult result = grader.gradeQuiz(questions, new int[]{1, 3, 0});

        assertEquals(0, result.getScore());
        assertArrayEquals(questions, result.getMissedQuestions());
    }

    @Test
    public void mixedAnswersWithOneMissedQuestion() {
        QuizResult result = grader.gradeQuiz(questions, new int[]{0, 1, 1});

        assertEquals(2, result.getScore());
        assertArrayEquals(new Question[]{second}, result.getMissedQuestions());
    }

    @Test
    public void missedQuestionsStayInQuizOrder() {
        QuizResult result = grader.gradeQuiz(questions, new int[]{1, 2, 0});

        assertEquals(1, result.getScore());
        assertArrayEquals(new Question[]{first, third}, result.getMissedQuestions());
    }

    @Test
    public void lowestValidAnswerIsAccepted() {
        QuizResult result = grader.gradeQuiz(new Question[]{first}, new int[]{0});

        assertEquals(1, result.getScore());
    }

    @Test
    public void highestValidAnswerIsAccepted() {
        Question question = new Question("Question with answer D", 3);

        QuizResult result = grader.gradeQuiz(new Question[]{question}, new int[]{3});

        assertEquals(1, result.getScore());
    }

    @Test
    public void returnsOriginalMissedQuestionObject() {
        QuizResult result = grader.gradeQuiz(new Question[]{second}, new int[]{0});

        assertSame(second, result.getMissedQuestions()[0]);
    }

    @Test
    public void leavesInputArraysUnchanged() {
        int[] answers = {3, 2, 0};

        grader.gradeQuiz(questions, answers);

        assertArrayEquals(new Question[]{first, second, third}, questions);
        assertArrayEquals(new int[]{3, 2, 0}, answers);
    }

    @Test
    public void gradesTwoSubmissionsIndependently() {
        QuizResult firstResult = grader.gradeQuiz(questions, new int[]{0, 2, 1});
        QuizResult secondResult = grader.gradeQuiz(questions, new int[]{0, 0, 1});

        assertEquals(3, firstResult.getScore());
        assertArrayEquals(new Question[0], firstResult.getMissedQuestions());
        assertEquals(2, secondResult.getScore());
        assertArrayEquals(new Question[]{second}, secondResult.getMissedQuestions());
    }

    @Test
    public void rejectsEmptyQuiz() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(new Question[0], new int[0]));
    }

    @Test
    public void rejectsTooFewAnswers() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(questions, new int[]{0, 2}));
    }

    @Test
    public void rejectsTooManyAnswers() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(questions, new int[]{0, 2, 1, 3}));
    }

    @Test
    public void rejectsNullQuestionArray() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(null, new int[]{0}));
    }

    @Test
    public void rejectsNullAnswerArray() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(questions, null));
    }

    @Test
    public void rejectsNullQuestionInsideArray() {
        Question[] quizWithMissingQuestion = {first, null};

        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(quizWithMissingQuestion, new int[]{0, 2}));
    }

    @Test
    public void rejectsStudentAnswerBelowZero() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(new Question[]{first}, new int[]{-1}));
    }

    @Test
    public void rejectsStudentAnswerAboveThree() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(new Question[]{first}, new int[]{4}));
    }

    @Test
    public void rejectsCorrectAnswerBelowZero() {
        Question invalidQuestion = new Question("Invalid answer key", -1);

        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(new Question[]{invalidQuestion}, new int[]{0}));
    }

    @Test
    public void rejectsCorrectAnswerAboveThree() {
        Question invalidQuestion = new Question("Invalid answer key", 4);

        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(new Question[]{invalidQuestion}, new int[]{0}));
    }

    @Test
    public void rejectsInvalidLastAnswerAfterValidAnswers() {
        assertThrows(IllegalArgumentException.class,
                () -> grader.gradeQuiz(questions, new int[]{0, 2, 4}));
    }
}