package uz.pdp.question_service.service;

import org.springframework.http.ResponseEntity;
import uz.pdp.question_service.entity.Question;
import uz.pdp.question_service.dto.QuestionCreateDTO;
import uz.pdp.question_service.entity.QuestionWrapper;
import uz.pdp.question_service.entity.Response;

import java.util.List;

public interface QuestionService {

    ResponseEntity<Question> createQuestion(QuestionCreateDTO questionCreateDTO);

    ResponseEntity<List<Question>> getAllQuestion();
    ResponseEntity<List<Question>> getAllQuestionByCategory(String category);

    ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numberOfQuestions);

    ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds);

    ResponseEntity<Integer> getScore(List<Response> responses);
}
