package com.microservices.questionservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.microservices.questionservice.model.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer>{

    List<Question> findByCategory(String category);

    @Query(value = "SELECT q.id FROM question q Where q.category=:category ORDER BY RANDOM() LIMIT :noOfQuestions", nativeQuery = true)

    List<Integer> findQuestionsByCategory(String category, Integer noOfQuestions);

    Optional<Question> findById(Integer id);
}
