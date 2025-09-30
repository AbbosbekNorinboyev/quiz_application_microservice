package uz.pdp.question_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import uz.pdp.question_service.entity.Question;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Integer> {
    @Query(value = "select * from question q where q.category = ?1", nativeQuery = true)
    List<Question> findQuestionsByCategory(String category);

    @Query(value = "select q.id from question q where q.category = :category order by random() limit :numberOfQuestion", nativeQuery = true)
    List<Integer> findRandomQuestionsByCategory(String category, int numberOfQuestion);
}