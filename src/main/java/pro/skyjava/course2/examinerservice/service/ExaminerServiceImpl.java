package pro.skyjava.course2.examinerservice.service;


import org.springframework.stereotype.Service;
import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.exception.TooManyQuestionsException;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;
    private final Random random = new Random();

    public ExaminerServiceImpl (QuestionService questionService){
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Collection<Question> allQuestions = questionService.getAll();

        if(amount > allQuestions.size()) {
            throw new TooManyQuestionsException(
                    amount + "questions requested. Only" + allQuestions.size()+ "questions available"
            );
        }

        Set<Question> result = new HashSet<>();
        while (result.size()<amount){
            Question randomQuestion = questionService.getRandomQuestion();
            if (randomQuestion != null) {
                result.add(randomQuestion);
            }
        }
        return result;
    }
}
