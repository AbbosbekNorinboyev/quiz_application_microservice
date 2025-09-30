package uz.pdp.quiz_service.service.impl;

import ch.qos.logback.classic.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import uz.pdp.quiz_service.entity.QuestionWrapper;
import uz.pdp.quiz_service.entity.Quiz;
import uz.pdp.quiz_service.entity.Response;
import uz.pdp.quiz_service.feign.QuizInterface;
import uz.pdp.quiz_service.repository.QuizRepository;
import uz.pdp.quiz_service.service.QuizService;

import java.util.Arrays;
import java.util.List;

@Service
public class QuizServiceImpl implements QuizService {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(QuizServiceImpl.class);

    private final QuizRepository quizRepository;
    private final QuizInterface quizInterface;

    public QuizServiceImpl(QuizRepository quizRepository, QuizInterface quizInterface) {
        this.quizRepository = quizRepository;
        this.quizInterface = quizInterface;
    }

    @Override
    public ResponseEntity<String> createQuiz(String category, int numberOfQuestion, String title) {
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numberOfQuestion).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepository.save(quiz);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found: " + id));
        System.out.println("quiz = " + quiz);
        List<Integer> questionIds = quiz.getQuestionIds();
        System.out.println("questionIds = " + questionIds);
        ResponseEntity<List<QuestionWrapper>> questionsFromId = quizInterface.getQuestionsFromId(questionIds);
        System.out.println("questionsFromId = " + Arrays.toString(questionsFromId.getBody().stream().toArray()));
        logger.info("Successfully retrieved questions for quiz ID {}: {}", id, questionsFromId.getBody());
        return new ResponseEntity<>(questionsFromId.getBody().stream().toList(), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        if (score.getStatusCode().is2xxSuccessful()) {
            return score;
        } else {
            return ResponseEntity.status(score.getStatusCode()).body(null);
        }
    }
}
