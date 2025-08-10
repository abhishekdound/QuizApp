package com.ABD.QUIZAPP.Repo;

import com.ABD.QUIZAPP.Model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
