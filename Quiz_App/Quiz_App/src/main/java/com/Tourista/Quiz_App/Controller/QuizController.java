package com.Tourista.Quiz_App.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Tourista.Quiz_App.Model.Response;
import com.Tourista.Quiz_App.Model.quixWrapper;
import com.Tourista.Quiz_App.Service.quizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {
    @Autowired
    quizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(
            @RequestParam String category,
            @RequestParam int numQ,
            @RequestParam String title) {

        return quizService.createquiz(category, numQ, title);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<quixWrapper>> getquizquestion(@PathVariable Integer id) {
        
        return quizService.getquizquestions(id);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitquiz (@PathVariable Integer id,@RequestBody List<Response> responces){
        return quizService.calculatresult(id,responces);
    }
}