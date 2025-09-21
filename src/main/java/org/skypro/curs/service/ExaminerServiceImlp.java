package org.skypro.curs.service;

import org.skypro.curs.domain.Question;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class ExaminerServiceImlp implements ExaminerService {
private final JavaQuestionService javaQuestionService;

    public ExaminerServiceImlp(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }
    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Число должно быть положительным"
            );
        }
        Collection<Question> allQuestions = javaQuestionService.getAll();
        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Requested amount (" + amount + ") exceeds available questions (" + allQuestions.size() + ")"
            );
        }

        Set<Question> uniqueQuestions = new HashSet<>();
        while (uniqueQuestions.size() < amount) {
            Question randomQuestion = javaQuestionService.getRandomQuestion();
            uniqueQuestions.add(randomQuestion);
        }

        return new ArrayList<>(uniqueQuestions);
    }
}
