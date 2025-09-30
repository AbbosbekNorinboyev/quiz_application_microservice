package uz.pdp.quiz_service.service;

import org.springframework.http.ResponseEntity;
import uz.pdp.quiz_service.entity.QuestionWrapper;
import uz.pdp.quiz_service.entity.Response;

import java.util.List;

public interface QuizService {

    ResponseEntity<String> createQuiz(String category, int numberOfQuestion, String title);

    ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id);

    ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses);
}
