package org.skypro.curs.service;

import org.skypro.curs.domain.Question;

import java.util.Collection;
import java.util.Set;

public class JavaQuestionService {
    //Реализуйте сервис
    //JavaQuestionService
    //, который будет работать с вопросами по Java. Он должен хранить список вопросов и обеспечивать работу с ним.
//Реализуйте метод
//getRandomQuestion
// с помощью класса
//Random
//. Он должен возвращать случайное число от нуля до максимального.
 Set<Question> questions;
 Question add(String question, String answer);
 Question add(Question question);
 Question remove(Question question);
 Collection <Question> getAll();
 Question getRandomeQuestion ();

}
