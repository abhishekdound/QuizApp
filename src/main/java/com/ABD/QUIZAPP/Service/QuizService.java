package com.ABD.QUIZAPP.Service;

import com.ABD.QUIZAPP.Model.QuestionWrapper;
import com.ABD.QUIZAPP.Model.Questions;
import com.ABD.QUIZAPP.Model.Quiz;
import com.ABD.QUIZAPP.Model.Response;
import com.ABD.QUIZAPP.Repo.QuestionDao;
import com.ABD.QUIZAPP.Repo.QuizDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class QuizService {
    @Autowired
    private QuestionDao questionDao;
    @Autowired
    private QuizDao quizDao;
    public Quiz createQuiz(String category, int numQ, String title) {
        List<Questions>questionsList=questionDao.findByCategoryAndNumber(category,numQ);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questionsList);
        return quizDao.save(quiz);
    }

    public List<QuestionWrapper> getQuestions(Integer id) {
        Quiz quiz=quizDao.findById(id).orElseThrow(()->new NullPointerException());
        List<Questions>questionsList=quiz.getQuestions();
        List<QuestionWrapper>questionWrapperList=new ArrayList<>();
        for (Questions questions:questionsList){
            QuestionWrapper questionWrapper=new QuestionWrapper(questions.getId(),questions.getQuestionTitle(),questions.getOption1(),questions.getOption2(),questions.getOption3(),questions.getOption4());
            questionWrapperList.add(questionWrapper);
        }

        return questionWrapperList;
    }

    public ResponseEntity<?> calculateResult(Integer id, List<Response> responseList) {
        try{
            Quiz quiz=quizDao.findById(id).orElseThrow(()->new RuntimeException("its null"));
            List<Questions>questionsList=quiz.getQuestions();
            Collections.sort(questionsList,Comparator.comparingInt(Questions::getId));
            int cnt=0;
            for (int i=0;i<responseList.size();i++){
                if(questionsList.get(i).getRightAnswer().equals(responseList.get(i).getResponse())){
                    ++cnt;
                }
            }
            return new ResponseEntity<>(cnt,HttpStatus.OK);

        } catch (RuntimeException e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Not Right Quiz Id", HttpStatus.BAD_REQUEST);

    }
}
