package quizgrading;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class QuestionTest {

    @Test
    public void storesQuestionText() {
        Question question = new Question("What is 2 + 2?", 1);

        assertEquals("What is 2 + 2?", question.getText());
    }

    @Test
    public void storesCorrectAnswer() {
        Question question = new Question("What is 2 + 2?", 1);

        assertEquals(1, question.getCorrectAnswer());
    }
}