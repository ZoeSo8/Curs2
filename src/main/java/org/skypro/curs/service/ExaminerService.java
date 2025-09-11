package org.skypro.curs.service;

import org.skypro.curs.domain.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection <Question> getQuestion (int amount);
}
