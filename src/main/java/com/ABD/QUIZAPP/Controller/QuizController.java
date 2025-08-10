package com.ABD.QUIZAPP.Controller;

import com.ABD.QUIZAPP.Model.QuestionWrapper;
import com.ABD.QUIZAPP.Model.Response;
import com.ABD.QUIZAPP.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/create")
    @ResponseBody
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int numQ,@RequestParam String title){
        try {
            if(quizService.createQuiz(category,numQ,title)==null){
                throw new Exception("");
            }
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Fail",HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/get/{id}")
    @ResponseBody
    public ResponseEntity<?> getQuestions(@PathVariable("id")Integer id){
        try{
            return new ResponseEntity<>(quizService.getQuestions(id),HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Not Created",HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/submit/{id}")
    @ResponseBody
    public ResponseEntity<?> submitQuiz(@PathVariable("id") Integer id,@RequestBody List<Response>responseList){
        return quizService.calculateResult(id,responseList);
    }



}
