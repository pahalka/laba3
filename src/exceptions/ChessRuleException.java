package exceptions;

public class ChessRuleException extends Exception {
    public ChessRuleException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Нарушение шахматного правила: " + super.getMessage();
    }
}