package com.quiz.quizapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quiz.quizapp.model.QuizResult;

public interface QuizResultRepository extends JpaRepository<QuizResult,Integer>{

    QuizResult findByEmailAndField(String email,String field);

    List<QuizResult> findByFieldOrderByPercentageDesc(String field);
    List<QuizResult> findAllByOrderByPercentageDesc();

}