package src.main.java.com.example;

/**
 * @author Ім'я та Прізвище
 * @version 1.1
 */
public class FiniteAutomaton {


    public enum State {
        S,      Start state / Reset
        ONE,    Found 'T'
        TWO,    Found 'TE'
        THREE,  Found 'TES'
        F      Final state - Found 'TEST'
    }

    private State currentState;

    public FiniteAutomaton() {
        this.currentState = State.S;
    }

    /**
     * @param input 
     * @return 
     */
    public State process(String input) {
        currentState = State.S;

        if (input == null || input.isEmpty()) {
            return currentState;
        }
        
        for (char c : input.toCharArray()) {
            transition(c);

            if (currentState == State.F) {
                return currentState; 
            }
        }

        return currentState;
    }

    /**
     * @param c
     */
    private void transition(char c) {
        switch (currentState) {
            case S:
                if (c == 'T') {
                    currentState = State.ONE;
                }
                break;

            case ONE:
                if (c == 'E') {
                    currentState = State.TWO;
                } else if (c == 'T') {
                    currentState = State.ONE;
                } else {
                    currentState = State.S;
                }
                break;

            case TWO:
                if (c == 'S') {
                    currentState = State.THREE;
                } else if (c == 'T') {
                    currentState = State.ONE;
                } else {
                    currentState = State.S;
                }
                break;

            case THREE:
                if (c == 'T') {
                    currentState = State.F;
                } else {
                    currentState = State.S;
                }
                break;

            case F:
                break;
        }
    }

    /**
     * @return Поточний стан (State).
     */
    public State getCurrentState() {
        return currentState;
    }
}

