package com.maanya.QuizApp.service;

import com.maanya.QuizApp.Question;
import com.maanya.QuizApp.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository questionRepository;

    public Question createQuestionService(Question question) {
        System.out.println("createQuestionService is working good");
        return questionRepository.save(question);
    }
}
