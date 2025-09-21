package org.skypro.curs.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.curs.domain.Question;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {
    @Mock
    private JavaQuestionService javaQuestionService;

    @InjectMocks
    private ExaminerServiceImlp examinerService;

    private Set<Question> testQuestions;

    @BeforeEach
    void setUp() {
        testQuestions = Set.of(
                new Question("Q1", "A1"),
                new Question("Q2", "A2"),
                new Question("Q3", "A3"),
                new Question("Q4", "A4"),
                new Question("Q5", "A5")
        );
    }

    @Test
    void testGetQuestionsValidAmount() {
        when(javaQuestionService.getAll()).thenReturn(testQuestions);
        when(javaQuestionService.getRandomQuestion())
                .thenReturn(new Question("Q1", "A1"))
                .thenReturn(new Question("Q2", "A2"))
                .thenReturn(new Question("Q3", "A3"));

        var result = examinerService.getQuestions(3);

        assertEquals(3, result.size());
        assertTrue(result.stream().allMatch(testQuestions::contains));
    }

    @Test
    void testGetQuestionsZeroAmount() {
        assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(0);
        });
    }

    @Test
    void testGetQuestionsNegativeAmount() {
        assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(-1);
        });
    }

    @Test
    void testGetQuestionsExceedingAmount() {
        when(javaQuestionService.getAll()).thenReturn(testQuestions);

        assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(10);
        });
    }

    @Test
    void testGetQuestionsUniqueResults() {
        when(javaQuestionService.getAll()).thenReturn(testQuestions);
        when(javaQuestionService.getRandomQuestion())
                .thenReturn(new Question("Q1", "A1"))
                .thenReturn(new Question("Q2", "A2"))
                .thenReturn(new Question("Q1", "A1")) // duplicate
                .thenReturn(new Question("Q3", "A3"));

        var result = examinerService.getQuestions(3);

        assertEquals(3, result.size());
        assertEquals(3, result.stream().distinct().count()); // All unique
    }
}
