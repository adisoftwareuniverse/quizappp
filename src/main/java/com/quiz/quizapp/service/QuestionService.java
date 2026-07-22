package com.quiz.quizapp.service;

import com.quiz.quizapp.model.Question;
import com.quiz.quizapp.model.QuizResult;
import com.quiz.quizapp.repository.QuestionRepository;
import com.quiz.quizapp.repository.QuizResultRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository questionRepository;

    @Autowired
    QuizResultRepository quizResultRepository;

    // ADD QUESTION
    public Question addQuestion(Question question){
        return questionRepository.save(question);
    }

    // GET QUESTIONS BY FIELD
    public List<Question> getQuestionsByField(String field){
        return questionRepository.findByField(field);
    }

    // SAVE QUIZ RESULT
    public QuizResult saveResult(String email,String field,int correct,int total){

        QuizResult result = quizResultRepository.findByEmailAndField(email,field);

        if(result == null){
            result = new QuizResult();
            result.setEmail(email);
            result.setField(field);
            result.setRoundsPlayed(0);
            result.setCorrectAnswers(0);
            result.setWrongAnswers(0);
        }

        int wrong = total - correct;

        result.setRoundsPlayed(result.getRoundsPlayed() + 1);
        result.setCorrectAnswers(result.getCorrectAnswers() + correct);
        result.setWrongAnswers(result.getWrongAnswers() + wrong);

        double percent = ((double)result.getCorrectAnswers() /
                (result.getCorrectAnswers() + result.getWrongAnswers())) * 100;

        result.setPercentage(percent);

        return quizResultRepository.save(result);
    }

    // GET USER PROGRESS
    public QuizResult getProgress(String email,String field){
        return quizResultRepository.findByEmailAndField(email,field);
    }

    // LEADERBOARD
    public List<QuizResult> getLeaderboard(String field){
        return quizResultRepository.findByFieldOrderByPercentageDesc(field);
    }

}