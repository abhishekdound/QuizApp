package com.ABD.QUIZAPP.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "QuizTable")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    @ManyToMany
    @JoinTable(name = "QuizToQuestion",joinColumns = @JoinColumn(name = "quizId"),inverseJoinColumns = @JoinColumn(name = "questionId"))
    List<Questions>questions;

    @Override
    public String toString() {
        return "Quiz{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", questions=" + questions +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Questions> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Questions> questions) {
        this.questions = questions;
    }

    public Quiz() {
    }

    public Quiz(Integer id, String title, List<Questions> questions) {
        this.id = id;
        this.title = title;
        this.questions = questions;
    }
}
