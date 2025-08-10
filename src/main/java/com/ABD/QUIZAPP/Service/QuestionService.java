package com.ABD.QUIZAPP.Service;

import com.ABD.QUIZAPP.Model.Questions;
import com.ABD.QUIZAPP.Repo.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionDao questionDao;
    public List<Questions> getAllQuestions() {
        return questionDao.findAll();
    }

    public List<Questions> getByCategory(String topic) {
        return questionDao.findByCategory(topic);
    }

    public Questions addQuestion(Questions question) {
        return questionDao.save(question);
    }
}
