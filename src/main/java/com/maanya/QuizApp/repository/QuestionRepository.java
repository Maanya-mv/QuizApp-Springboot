package com.maanya.QuizApp.repository;
import com.maanya.QuizApp.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question,Integer>{


}
