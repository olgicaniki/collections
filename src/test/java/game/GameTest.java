package game;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameTest {

    @Test
    public void firstPlayerWins() {
        Game game = new Game();
        Player player1 = new Player(1, "Аня", 100);
        Player player2 = new Player(2, "Петя", 80);

        game.register(player1);
        game.register(player2);

        int actual = game.round("Аня", "Петя");
        int expected = 1;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void secondPlayerWins() {
        Game game = new Game();
        Player player1 = new Player(1, "Аня", 80);
        Player player2 = new Player(2, "Петя", 100);

        game.register(player1);
        game.register(player2);

        int actual = game.round("Аня", "Петя");
        int expected = 2;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void playersAreEqualInStrength() {
        Game game = new Game();
        Player player1 = new Player(1, "Аня", 100);
        Player player2 = new Player(2, "Петя", 100);

        game.register(player1);
        game.register(player2);

        int actual = game.round("Аня", "Петя");
        int expected = 0;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionWhenFirstPlayerIsNotRegistered() {
        Game game = new Game();

        Player player2 = new Player(2, "Петя", 80);

        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Аня", "Петя");
        });
    }

    @Test
    public void shouldThrowExceptionWhenSecondPlayerIsNotRegistered() {
        Game game = new Game();
        Player player1 = new Player(1, "Аня", 100);

        game.register(player1);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Аня", "Петя");
        });
    }

    @Test
    public void shouldThrowExceptionWhenBothPlayersAreNotRegistered() {
        Game game = new Game();

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Аня", "Петя");
        });
    }
}