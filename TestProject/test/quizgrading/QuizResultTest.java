package quizgrading;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

public class QuizResultTest {

    @Test
    public void storesScore() {
        QuizResult result = new QuizResult(3, 3, new Question[0]);

        assertEquals(3, result.getScore());
    }

    @Test
    public void storesMissedQuestionsInOrder() {
        Question first = new Question("First missed question", 0);
        Question second = new Question("Second missed question", 2);
        QuizResult result = new QuizResult(1, 3, new Question[]{first, second});

        assertArrayEquals(new Question[]{first, second}, result.getMissedQuestions());
    }

    @Test
    public void changingInputArrayDoesNotChangeResult() {
        Question original = new Question("Original question", 0);
        Question[] missed = {original};
        QuizResult result = new QuizResult(0, 1, missed);

        missed[0] = new Question("Replacement question", 1);

        assertSame(original, result.getMissedQuestions()[0]);
    }

    @Test
    public void changingReturnedArrayDoesNotChangeResult() {
        Question original = new Question("Original question", 0);
        QuizResult result = new QuizResult(0, 1, new Question[]{original});

        Question[] returnedQuestions = result.getMissedQuestions();
        returnedQuestions[0] = new Question("Replacement question", 1);

        assertSame(original, result.getMissedQuestions()[0]);
    }

    @Test
    public void gradeAStartsAt90Percent() {
        assertEquals("A", resultWithScore(9, 10).getLetterGrade());
        assertEquals("A", resultWithScore(10, 10).getLetterGrade());
    }

    @Test
    public void gradeBPlusStartsAt85Percent() {
        QuizResult result = resultWithScore(17, 20);

        assertEquals(85.0, result.getPercentage(), 0.001);
        assertEquals("B+", result.getLetterGrade());

        QuizResult justBelowA = resultWithScore(179, 200);
        assertEquals(89.5, justBelowA.getPercentage(), 0.001);
        assertEquals("B+", justBelowA.getLetterGrade());
    }

    @Test
    public void gradeBStartsAt80Percent() {
        assertEquals("B", resultWithScore(8, 10).getLetterGrade());
        assertEquals("B", resultWithScore(84, 100).getLetterGrade());
    }

    @Test
    public void gradeCPlusStartsAt75Percent() {
        assertEquals("C+", resultWithScore(15, 20).getLetterGrade());
        assertEquals("C+", resultWithScore(79, 100).getLetterGrade());
    }

    @Test
    public void gradeCStartsAt70Percent() {
        assertEquals("C", resultWithScore(7, 10).getLetterGrade());
        assertEquals("C", resultWithScore(74, 100).getLetterGrade());
    }

    @Test
    public void gradeDPlusStartsAt65Percent() {
        assertEquals("D+", resultWithScore(13, 20).getLetterGrade());
        assertEquals("D+", resultWithScore(69, 100).getLetterGrade());
    }

    @Test
    public void gradeDStartsAt60Percent() {
        assertEquals("D", resultWithScore(6, 10).getLetterGrade());
        assertEquals("D", resultWithScore(64, 100).getLetterGrade());
    }

    @Test
    public void gradeFIsBelow60Percent() {
        assertEquals("F", resultWithScore(59, 100).getLetterGrade());
        assertEquals("F", resultWithScore(0, 10).getLetterGrade());
    }

 
    private QuizResult resultWithScore(int score, int total) {
        Question[] missed = new Question[total - score];

        for (int i = 0; i < missed.length; i++) {
            missed[i] = new Question("Missed question " + (i + 1), 0);
        }

        return new QuizResult(score, total, missed);
    }

@Test
public void rejectsInvalidScoreOrTotal() {
    Question[] missed = new Question[0];

    assertThrows(IllegalArgumentException.class,
            () -> new QuizResult(0, 0, missed));

    assertThrows(IllegalArgumentException.class,
            () -> new QuizResult(0, -1, missed));

    assertThrows(IllegalArgumentException.class,
            () -> new QuizResult(-1, 10, missed));

    assertThrows(IllegalArgumentException.class,
            () -> new QuizResult(11, 10, missed));
}
}