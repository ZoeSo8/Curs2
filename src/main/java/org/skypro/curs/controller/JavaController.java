package org.skypro.curs.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class JavaController {
    //Пользователь обращается к адресу:
    ///exam/get/{amount}
    //.
    //Пользователь получает список случайных вопросов и ответов. Количество вопросов равно
    //amount
    //.
    //Пользователь может добавлять, получать и удалять вопросы из хранилища вопросов:
    ///exam/java/(add/remove/find)
    //Создайте контроллер
    //JavaQuestionController
    //. Он должен позволять пользователю добавлять, просматривать и удалять вопросы по Java.
    //Методы контроллера:
    //Добавить вопрос:
    ///exam/java/add?question=QuestionText&answer=QuestionAnswer
    //Удалить вопрос:
    ///exam/java/remove?question=QuestionText&answer=QuestionAnswer
    //Получить все вопросы:
    ///exam/java
    0
    

}
