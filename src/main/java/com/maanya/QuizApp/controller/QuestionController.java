package com.maanya.QuizApp.controller;

import com.maanya.QuizApp.Question;
import com.maanya.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    //Create Single Question at once
    @PostMapping("/createQn")
    public Question createQuestionController(Question question){
        System.out.println("createQuestionController method is working");
        return questionService.createQuestionService(question);
    }



}
