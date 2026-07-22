package com.quiz.quizapp.controller;

import com.quiz.quizapp.model.Question;
import com.quiz.quizapp.model.QuizResult;
import com.quiz.quizapp.service.QuestionService;
import com.quiz.quizapp.service.QuizResultService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/quiz")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private QuizResultService quizResultService;

    // ADD QUESTION
    @PostMapping("/add")
    public Question addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    // GET QUESTIONS BY FIELD
    @GetMapping("/field/{field}")
    public List<Question> getQuestions(@PathVariable String field) {
        return questionService.getQuestionsByField(field);
    }

    // SUBMIT QUIZ RESULT
    @PostMapping("/submit")
    public String submitQuiz(
            @RequestParam String email,
            @RequestParam String field,
            @RequestParam int correct,
            @RequestParam int total,
            @RequestParam int round) {

        quizResultService.saveResult(email, field, correct, total, round);

        return "Result Saved";
    }

    // GET USER PROGRESS
    @GetMapping("/progress")
    public QuizResult getProgress(
            @RequestParam String email,
            @RequestParam String field) {

        return quizResultService.getUserStats(email, field);
    }

    // LEADERBOARD (FIELD WISE)
    @GetMapping("/leaderboard/{field}")
    public List<QuizResult> getLeaderboard(@PathVariable String field) {
        return quizResultService.getLeaderboard(field);
    }

@GetMapping("/leaderboard")
public List<QuizResult> getAllLeaderboard() {
    return quizResultService.getAllResults();
}
}
