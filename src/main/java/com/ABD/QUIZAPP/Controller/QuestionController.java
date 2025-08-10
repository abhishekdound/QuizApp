package com.ABD.QUIZAPP.Controller;

import com.ABD.QUIZAPP.Model.Questions;
import com.ABD.QUIZAPP.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/allQuestions")
    @ResponseBody
    public ResponseEntity<List<Questions>> getAllquestions(){
        return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
    }

    @GetMapping("/category/{topic}")
    @ResponseBody
    public ResponseEntity<List<Questions>> getQuestionByCategory(@PathVariable("topic") String topic){
        return new ResponseEntity<>(questionService.getByCategory(topic),HttpStatus.OK);
    }

    @PostMapping("/add")
    @ResponseBody
    public ResponseEntity<Questions> addQuestion(@RequestBody Questions question){
        return new ResponseEntity<>(questionService.addQuestion(question),HttpStatus.OK);
    }


}
