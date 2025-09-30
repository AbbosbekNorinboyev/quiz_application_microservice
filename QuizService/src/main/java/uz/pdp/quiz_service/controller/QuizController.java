package uz.pdp.quiz_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.quiz_service.dto.QuizCreateDTO;
import uz.pdp.quiz_service.entity.QuestionWrapper;
import uz.pdp.quiz_service.entity.Response;
import uz.pdp.quiz_service.service.QuizService;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
@RequiredArgsConstructor
public class QuizController {
    private final QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizCreateDTO quizCreateDTO) {
        return quizService.createQuiz(
                quizCreateDTO.getCategoryName(),
                quizCreateDTO.getNumberOfQuestions(),
                quizCreateDTO.getTitle());
    }

    @PostMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id) {
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> createQuizSubmit(@PathVariable Integer id,
                                                    @RequestBody List<Response> responses) {
        return quizService.calculateResult(id, responses);
    }
}
