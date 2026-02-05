package pro.skyjava.course2.examinerservice.service;

import org.junit.jupiter.api.Test;
import pro.skyjava.course2.examinerservice.domain.Question;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    private final JavaQuestionService service = new JavaQuestionService();

    @Test
    void addQuestionWithParams(){
        Question expected = new Question("what is OOP?", "Object oriented programming");
        Question actual = service.add("what is OOP?", "Object oriented programming");
        assertEquals(expected, actual);
        assertTrue(service.getAll().contains(expected));
    }

    @Test
    void addDuplicateQuestion(){
        Question question = new Question("question", "answer");
        service.add(question);
        service.add(question);//duplicatie

        assertEquals(1, service.getAll().size());
    }

    @Test
    void removeQuestion(){
        Question question = new Question("What color of lemon?", "Yellow");
        service.add(question);

        Question removed = service.remove(question);
        assertEquals(question, removed);
        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void getRandomQuestionFronEmpty() {
        assertNull(service.getRandomQuestion());
    }

    @Test
    void getRandomQuestion(){
        Question q1 = new Question("q1","a1");
        Question q2 = new Question("q2", "a2");
        service.add(q1);
        service.add(q2);

        Question random = service.getRandomQuestion();
        assertTrue(random.equals(q1) || random.equals(q2));
    }



}
