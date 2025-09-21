package org.skypro.curs.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.curs.domain.Question;

import java.util.Collection;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void setUp() {
        javaQuestionService = new JavaQuestionService();
    }

    @Test
    void testAddQuestion() {
        Question result = javaQuestionService.add("What is Java?", "A programming language");

        assertEquals("What is Java?", result.getQuestion());
        assertEquals("A programming language", result.getAnswer());

        Collection<Question> allQuestions = javaQuestionService.getAll();
        assertEquals(1, allQuestions.size());
        assertTrue(allQuestions.contains(result));
    }

    @Test
    void testRemoveQuestion() {
        javaQuestionService.add("Q1", "A1");
        Question toRemove = javaQuestionService.add("Q2", "A2");

        Question removed = javaQuestionService.remove("Q2", "A2");

        assertEquals(toRemove, removed);
        assertEquals(1, javaQuestionService.getAll().size());
    }

    @Test
    void testRemoveNonExistentQuestion() {
        assertThrows(NoSuchElementException.class, () -> {
            javaQuestionService.remove("Non-existent", "Answer");
        });
    }

    @Test
    void testGetAllQuestions() {
        javaQuestionService.add("Q1", "A1");
        javaQuestionService.add("Q2", "A2");

        Collection<Question> all = javaQuestionService.getAll();

        assertEquals(2, all.size());
    }

    @Test
    void testGetRandomQuestion() {
        javaQuestionService.add("Q1", "A1");
        javaQuestionService.add("Q2", "A2");

        Question random = javaQuestionService.getRandomQuestion();

        assertNotNull(random);
        assertTrue(random.getQuestion().equals("Q1") || random.getQuestion().equals("Q2"));
    }




}
