package pro.skyjava.course2.examinerservice.service;

import pro.skyjava.course2.examinerservice.domain.Question;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void setQuestionSuccess(){
        List<Question> allQuestions = Arrays.asList(
                new Question("q1", "a1"),
                new Question("q2", "a2"),
                new Question("q3", "a3"),
                new Question("q4", "a4")
        );

        when(questionService.getAll()).thenReturn(allQuestions);
        when(questionService.getRandomQuestion())
                .thenReturn(allQuestions.get(0))
                .thenReturn(allQuestions.get(1))
                .thenReturn(allQuestions.get(2));

        Collection<Question> result = examinerService.getQuestions(3);

        assertEquals(3, result.size());
        verify(questionService, times(3)).getRandomQuestion();
    }

    @Test
    void qetQuestionsTooManyRequested(){
        List<Question> allQuestions = Arrays.asList(
                new Question("q1","a1"),
                new Question("q2","a2")
        );

        when(questionService.getAll()).thenReturn(allQuestions);

        assertThrows(IllegalAccessException.class,
                () -> examinerService.getQuestions(5));
    }

    @Test
    void getQuestionUniqueCheck(){
        Question sameQuestion = new Question("Q", "A");
        List<Question> allQuestions = Arrays.asList(sameQuestion, sameQuestion);

        when(questionService.getAll()).thenReturn(allQuestions);
        when(questionService.getRandomQuestion()).thenReturn(sameQuestion);


        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(1, result.size());
    }
}
