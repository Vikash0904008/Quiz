package com.Tourista.Quiz_App.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Tourista.Quiz_App.Model.questionModel;
import com.Tourista.Quiz_App.Service.questionService;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    questionService questionService;

    @GetMapping("allquestions")
    public ResponseEntity<List<questionModel>> getquestion() {
        return questionService.getallquestion();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<questionModel>> getquestionbycategory(@PathVariable String category) {
        return questionService.getbycategory(category);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addquestion(@RequestBody questionModel questionModel) {
        return questionService.addquestion(questionModel);
    }

    @DeleteMapping("delete{id}")
    public ResponseEntity<String> deletequestion(@PathVariable Integer id) {
        return questionService.deletebyid(id);
    }

    @PutMapping("/update{id}")
    public ResponseEntity<String> updatequestion(@PathVariable Integer id, @RequestBody questionModel updatequestion) {
        return questionService.updatedquestion(id, updatequestion);
    }
}