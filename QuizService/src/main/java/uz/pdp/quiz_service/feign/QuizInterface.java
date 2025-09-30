package uz.pdp.quiz_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import uz.pdp.quiz_service.entity.QuestionWrapper;
import uz.pdp.quiz_service.entity.Response;

import java.util.List;

@FeignClient(value = "QUESTION-SERVICE")
public interface QuizInterface {


    @GetMapping("/api/questions/generate")
    ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName,
                                                      @RequestParam Integer numberOfQuestions);

    /**
     * berilgan id lar asosida result qaytarib beradi
     */
    @PostMapping("/api/questions/getQuestions")
    ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds);

    /**
     * Metod foydalanuvchining javoblari ro'yxatini olib, har bir javobni tegishli savolning to'g'ri javobi bilan solishtiradi. Natijada, foydalanuvchi bergan to'g'ri javoblar sonini qaytaradi.
     */
    @PostMapping("/api/questions/getScore")
    ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
}
