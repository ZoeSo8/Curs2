package org.skypro.curs.service;

import org.skypro.curs.domain.Question;
import org.springframework.stereotype.Service;

import java.util.Collection;

public interface ExaminerService {
    Collection <Question> getQuestions (int amount);
   }
