package com.Tourista.Quiz_App.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Tourista.Quiz_App.Model.quizModel;

public interface quizDao extends JpaRepository<quizModel,Integer> {
    
} 
