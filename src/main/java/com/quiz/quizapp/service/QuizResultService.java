package com.quiz.quizapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quiz.quizapp.model.QuizResult;
import com.quiz.quizapp.repository.QuizResultRepository;

@Service
public class QuizResultService {

    @Autowired
    QuizResultRepository quizResultRepository;

    // GET USER PROGRESS
    public QuizResult getUserStats(String email, String field){
        return quizResultRepository.findByEmailAndField(email, field);
    }

    // SAVE QUIZ RESULT WITH ROUND CONTROL
    public void saveResult(String email, String field, int correct, int total, int round) {

        QuizResult result = quizResultRepository.findByEmailAndField(email, field);

        if (result == null) {
            // ✅ First time playing this field
            result = new QuizResult();
            result.setEmail(email);
            result.setField(field);
            result.setRoundsPlayed(1);
            result.setCorrectAnswers(correct);
            result.setWrongAnswers(total - correct);

        } else {
            // ✅ Always increment rounds by 1 (never trust JS round number)
            result.setRoundsPlayed(result.getRoundsPlayed() + 1);
            result.setCorrectAnswers(result.getCorrectAnswers() + correct);
            result.setWrongAnswers(result.getWrongAnswers() + (total - correct));
        }

        int totalQuestions = result.getCorrectAnswers() + result.getWrongAnswers();
        double percentage = ((double) result.getCorrectAnswers() / totalQuestions) * 100;
        result.setPercentage(percentage);

        quizResultRepository.save(result);
    }
    // LEADERBOARD
    public List<QuizResult> getLeaderboard(String field){
        return quizResultRepository.findByFieldOrderByPercentageDesc(field);
    }


public List<QuizResult> getAllResults() {
	return quizResultRepository.findAllByOrderByPercentageDesc();
}
}