package uz.pdp.quiz_service.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@ToString
@Builder
public class QuizCreateDTO {
    private String categoryName;
    private Integer numberOfQuestions;
    private String title;

    public String getCategoryName() {
        return categoryName;
    }

    public Integer getNumberOfQuestions() {
        return numberOfQuestions;
    }

    public String getTitle() {
        return title;
    }
}
