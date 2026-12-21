package com.Tourista.Quiz_App.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Tourista.Quiz_App.Dao.questionDao;
import com.Tourista.Quiz_App.Model.questionModel;

@Service
public class questionService {
    @Autowired
    questionDao questionDao;

    public ResponseEntity<List<questionModel>> getallquestion() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(questionDao.findAll(), HttpStatus.NOT_FOUND);

    }

    public ResponseEntity<List<questionModel>> getbycategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> addquestion(questionModel questionModel) {
        try {
            questionDao.save(questionModel);
            return new ResponseEntity<>("Sucessly added", HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Failed to add", HttpStatus.NOT_ACCEPTABLE);
    }

    public ResponseEntity<String> deletebyid(Integer id) {
        try {
            questionDao.deleteById(id);
            return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        questionDao.deleteById(id);
        return new ResponseEntity<>("Deleted Successfully", HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> updatedquestion(Integer id, questionModel updatequestion) {
        try {
            questionModel existing = questionDao.findById(id)
                    .orElseThrow(() -> new RuntimeException("Question Not Found " + id));

            existing.setQuestionTitle(updatequestion.getQuestionTitle());
            existing.setOption1(updatequestion.getOption1());
            existing.setOption2(updatequestion.getOption2());
            existing.setOption3(updatequestion.getOption3());
            existing.setOption4(updatequestion.getOption4());
            existing.setCorrectAnswer(updatequestion.getCorrectAnswer());
            existing.setDifficultyLevel(updatequestion.getDifficultyLevel());
            existing.setCategory(updatequestion.getCategory());

            questionDao.save(existing);
            return new ResponseEntity<>("Updated successfully", HttpStatus.ACCEPTED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        questionModel existing = questionDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Question Not Found " + id));

        existing.setQuestionTitle(updatequestion.getQuestionTitle());
        existing.setOption1(updatequestion.getOption1());
        existing.setOption2(updatequestion.getOption2());
        existing.setOption3(updatequestion.getOption3());
        existing.setOption4(updatequestion.getOption4());
        existing.setCorrectAnswer(updatequestion.getCorrectAnswer());
        existing.setDifficultyLevel(updatequestion.getDifficultyLevel());
        existing.setCategory(updatequestion.getCategory());
        questionDao.save(existing);
        return new ResponseEntity<>("Updated successfully", HttpStatus.NOT_MODIFIED);
    }

}
