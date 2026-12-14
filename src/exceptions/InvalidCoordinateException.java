package exceptions;

public class InvalidCoordinateException extends RuntimeException {
    private final int x;
    private final int y;

    public InvalidCoordinateException(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String getMessage() {
        return "Неверные координаты: (" + x + ", " + y + ")";
    }
}