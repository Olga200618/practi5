package src.test.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author  Ім'я та Прізвище
 * @version 1.1
 */
@DisplayName("Тестування Скінченного Автомата для розпізнавання 'TEST'")
public class FiniteAutomatonTest {


    @ParameterizedTest(name = "Вхід: \"{0}\" -> Очікуваний стан: {1}")
    @CsvSource({
            "TEST, F",
            "abcTESTxyz, F",
            "TTEST, F",
            "TETEST, F",
            "TESTEST, F",
            "aTESTbTESTc, F",
            "TTTESTT, F",

            "TES, THREE",
            "TE, TWO",
            "T, ONE",
            "TTES, TWO",
            "TET, ONE", 
            
            "abc, S",
            "ZXCV, S",
            "TEZT, S",
            "TAST, S",
            "test, S", 
            
            "'', S",
            "t, S",
            "AETST, ONE" 
    })
    public void testAutomatonTransitions(String input, String expectedState) {
        FiniteAutomaton automaton = new FiniteAutomaton();
        FiniteAutomaton.State result = automaton.process(input);
        FiniteAutomaton.State expected = FiniteAutomaton.State.valueOf(expectedState);

        assertEquals(expected, result,
                String.format("Для входу '%s' очікувався стан %s, але отримано %s",
                        input, expected, result));
    }

    @Test
    @DisplayName("Перевірка обробки null")
    public void testNullInput() {
        FiniteAutomaton automaton = new FiniteAutomaton();
        FiniteAutomaton.State result = automaton.process(null);
        assertEquals(FiniteAutomaton.State.S, result, "Null повинен повертати початковий стан S.");
    }

    @Test
    @DisplayName("Перевірка досягнення кінцевого стану F")
    public void testIsFinalState_Success() {
        FiniteAutomaton automaton = new FiniteAutomaton();
        FiniteAutomaton.State result = automaton.process("SOME TEXT WITH TEST INSIDE");
        assertTrue(result.equals(FiniteAutomaton.State.F), "Має бути досягнутий кінцевий стан F.");
    }

    @Test
    @DisplayName("Перевірка скидання стану при повторному виклику process()")
    public void testMultipleResets() {
        FiniteAutomaton automaton = new FiniteAutomaton();

=        assertEquals(FiniteAutomaton.State.F, automaton.process("TEST"), "Перший прохід має бути F.");

        assertEquals(FiniteAutomaton.State.THREE, automaton.process("TES"), "Другий прохід має зупинитися на THREE.");
    }
}