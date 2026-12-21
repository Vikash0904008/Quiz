package com.Tourista.Quiz_App.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.Tourista.Quiz_App.Dao.questionDao;
import com.Tourista.Quiz_App.Dao.quizDao;
import com.Tourista.Quiz_App.Model.Response;
import com.Tourista.Quiz_App.Model.questionModel;
import com.Tourista.Quiz_App.Model.quixWrapper;
import com.Tourista.Quiz_App.Model.quizModel;

@Service
public class quizService {
    @Autowired
    quizDao quizDao;
    @Autowired
    questionDao questionDao;

    public ResponseEntity<String> createquiz(String category, int numQ,
            String title) {
        List<questionModel> questions = questionDao.findquestionbycategory(category, numQ);

        quizModel quizModel = new quizModel();
        quizModel.setTitle(title);
        quizModel.setQuestions(questions);
        quizDao.save(quizModel);
        return new ResponseEntity<>("Sucess", HttpStatus.CREATED);
    }

    public ResponseEntity<List<quixWrapper>> getquizquestions(Integer id) {
        Optional<quizModel> quizModel = quizDao.findById(id);
        List<questionModel> questionfromDB = quizModel.get().getQuestions();
        List<quixWrapper> questionforuser = new ArrayList<>();
        for (questionModel q : questionfromDB) {
            quixWrapper qw = new quixWrapper(
                    q.getId(),
                    q.getQuestionTitle(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4());
            questionforuser.add(qw);
        }

        return new ResponseEntity<>(questionforuser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculatresult(Integer id, List<Response> responces) {
        Optional<quizModel> quizOptional = quizDao.findById(id);
        if (quizOptional.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        List<questionModel> questionModels = quizOptional.get().getQuestions();
        int right = 0;
        int i = 0;
        for (Response responce : responces) {
            if (i < questionModels.size()
                    && responce.getResponce() != null
                    && responce.getResponce().equals(questionModels.get(i).getCorrectAnswer())) {
                right++;
            }
            i++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
