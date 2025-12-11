package src.main.java.com.example;

/**
 * @author [Ваше Ім'я та Прізвище]
 * @version 1.1
 */
public class Main {
    public static void main(String[] args) {
        FiniteAutomaton automaton = new FiniteAutomaton();

        String[] testInputs = {
                "abcTESTabc",   // F (знайдено)
                "abcTES",       // THREE (неповний)
                "TTEST",        // F (перекриття)
                "TETEST",       // F (перекриття)
                "TEST",         // F
                "test",         // S (регістрочутливий)
                "TAXT",         // S
                ""              // S (порожній)
        };

        System.out.println("=== Демонстрація Скінченного Автомата (TEST) ===\n");

        for (String input : testInputs) {
            FiniteAutomaton.State result = automaton.process(input);
            System.out.printf("Вхід: %-15s -> Кінцевий стан: %s%n",
                    "\"" + input + "\"", result);
        }

        System.out.println("\n--- Результати ---");
        System.out.println("Стан F означає, що послідовність 'TEST' була знайдена.");
        System.out.println("Інші стани вказують на неповну або відсутню послідовність.");
    }
}