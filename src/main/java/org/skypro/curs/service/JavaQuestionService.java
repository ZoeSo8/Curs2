package org.skypro.curs.service;

import org.skypro.curs.domain.Question;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class JavaQuestionService implements QuestionService{
    private final Set<Question> questions = ConcurrentHashMap.newKeySet();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question remove(String question, String answer) {
        Question questionToRemove = new Question(question, answer);
        if (questions.remove(questionToRemove)) {
            return questionToRemove;
        }
        throw new NoSuchElementException ("Вопрос не найден");
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableSet(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new NoSuchElementException("Нет подходящего вопроса");
        }
        int randomIndex = random.nextInt(questions.size());
        return questions.stream()
                .skip(randomIndex)
                .findFirst()
                .orElseThrow();
    }

    Question abstractionOOP = new Question("Дайте определение принципа абстракции в ООП", "Абстракция позволяет работать на высоком уровне, не вдаваясь в детали реализации");
    Question index = new Question("Что такое индексы?","Тема миграции и индексы");
    Question nonEqualsAndHash = new Question("Что будет если не переопределить Equals and hashCode","По умолчанию реализацию методов Object, сравнивать по ссылкам ане содержимому, возвращает хэш-код на основе адреса в памяти");
    Question poly0morphismOOP = new Question("Полиморфизм в ООП?","Кнопка одна, но действие разное. Одинаковая специализация, разная реализация");

}
