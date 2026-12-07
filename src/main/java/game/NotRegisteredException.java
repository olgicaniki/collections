package game;

public class NotRegisteredException extends RuntimeException {
    public NotRegisteredException(String name) {
        super("Игрок с ником " + name + " не найден!");
    }
}