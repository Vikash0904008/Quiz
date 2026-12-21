package com.Tourista.Quiz_App.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Tourista.Quiz_App.Model.questionModel;

public interface questionDao extends JpaRepository<questionModel, Integer> {

    List<questionModel> findByCategory(String category);

    @Query(value = "SELECT *FROM question_model q WHERE q.category = :category ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
    List<questionModel> findquestionbycategory(String category, int numQ);
}
