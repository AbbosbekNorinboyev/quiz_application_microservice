package uz.pdp.question_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.question_service.dto.QuestionCreateDTO;
import uz.pdp.question_service.entity.Question;
import uz.pdp.question_service.entity.QuestionWrapper;
import uz.pdp.question_service.entity.Response;
import uz.pdp.question_service.service.QuestionService;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;
    private final Environment environment;

    @PostMapping
    public ResponseEntity<Question> createQuestion(@RequestBody QuestionCreateDTO questionCreateDTO) {
        return questionService.createQuestion(questionCreateDTO);
    }

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestion() {
        return questionService.getAllQuestion();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getAllQuestionByCategory(@PathVariable String category) {
        return questionService.getAllQuestionByCategory(category);
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName,
                                                             @RequestParam Integer numberOfQuestions) {
        return questionService.getQuestionsForQuiz(categoryName, numberOfQuestions);
    }

    /**
     * berilgan id lar asosida result qaytarib beradi
     */
    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {
        System.out.println("environment.getProperty(\"local.server.port\") = " + environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
    }

    /**
     * Metod foydalanuvchining javoblari ro'yxatini olib, har bir javobni tegishli savolning to'g'ri javobi bilan solishtiradi. Natijada, foydalanuvchi bergan to'g'ri javoblar sonini qaytaradi.
     */
    @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses) {
        return questionService.getScore(responses);
    }
}
