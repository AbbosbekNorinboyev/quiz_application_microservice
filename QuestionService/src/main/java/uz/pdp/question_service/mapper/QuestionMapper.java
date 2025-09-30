package uz.pdp.question_service.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.question_service.dto.QuestionCreateDTO;
import uz.pdp.question_service.entity.Question;

@Component
public class QuestionMapper {
    public Question toEntity(QuestionCreateDTO questionCreateDTO) {
        return Question.builder()
                .questionTitle(questionCreateDTO.getQuestionTitle())
                .option1(questionCreateDTO.getOption1())
                .option2(questionCreateDTO.getOption2())
                .option3(questionCreateDTO.getOption3())
                .option4(questionCreateDTO.getOption4())
                .rightAnswer(questionCreateDTO.getRightAnswer())
                .difficultyLevel(questionCreateDTO.getDifficultyLevel())
                .category(questionCreateDTO.getCategory())
                .build();
    }

    public Question toDto(Question question) {
        return Question.builder()
                .questionTitle(question.getQuestionTitle())
                .option1(question.getOption1())
                .option2(question.getOption2())
                .option3(question.getOption3())
                .option4(question.getOption4())
                .rightAnswer(question.getRightAnswer())
                .difficultyLevel(question.getDifficultyLevel())
                .category(question.getCategory())
                .build();
    }
}
