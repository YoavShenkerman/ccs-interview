package server;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameLogicTest {
    private final GameLogic gameLogic = new GameLogic();


    @Test
    void testValidateGuess() {
    /* Example inputs:
    valid: "007123", "1181", " 1022  "
    invalid: "$", "-15", " "
    */

        assertAll("Validate Guess Tests",
                // Valid inputs
                () -> assertEquals(9999, GameLogic.validateGuess("9999")),
                () -> assertEquals(1000, GameLogic.validateGuess("1000")),
                () -> assertEquals(7123, GameLogic.validateGuess("007123")),
                () -> assertEquals(1181, GameLogic.validateGuess("1181")),
                () -> assertEquals(1022, GameLogic.validateGuess(" 1022  ")),
                () -> assertEquals(5555, GameLogic.validateGuess("5555")),

                // Invalid inputs
                () -> assertEquals(-1, GameLogic.validateGuess("1")),
                () -> assertEquals(-1, GameLogic.validateGuess("11")),
                () -> assertEquals(-1, GameLogic.validateGuess("111")),
                () -> assertEquals(-1, GameLogic.validateGuess("11111")),
                () -> assertEquals(-1, GameLogic.validateGuess("-15")),
                () -> assertEquals(-1, GameLogic.validateGuess(" ")),
                () -> assertEquals(-1, GameLogic.validateGuess("$")),
                () -> assertEquals(-1, GameLogic.validateGuess("12#4"))
        );
    }

    @Test
    void testGenerateSecretCode() {
        assertAll("Generate Secret Code Logic",
                // Even sum -> Reverse
                () -> assertEquals(4321, gameLogic.processCodeLogic(1234), "Even sum (10) should reverse 1234 to 4321"),
                () -> assertEquals(2121, gameLogic.processCodeLogic(1212), "Even sum (6) should reverse 1212 to 2121"),

                // Odd sum -> Increment
                () -> assertEquals(2223, gameLogic.processCodeLogic(1112), "Odd sum (5) should increment 1112 to 2223"),
                () -> assertEquals(1009, gameLogic.processCodeLogic(9998), "Odd sum (35) should increment 9998 and handle leading zero"),

                // Palindromes (Resulting in 7777)
                () -> assertEquals(7777, gameLogic.processCodeLogic(1001), "1001 is even sum, reverses to 1001 (palindrome) -> 7777"),
                () -> assertEquals(7777, gameLogic.processCodeLogic(1331), "1331 is even sum, reverses to 1331 (palindrome) -> 7777"),
                () -> assertEquals(2111, gameLogic.processCodeLogic(1000), "1000 is odd sum, increments to 2111 (not palindrome)"),
                () -> assertEquals(7777, gameLogic.processCodeLogic(9999), "9999 is even sum, reverses to 9999 (palindrome) -> 7777")
        );
    }

    @Test
    void testGenerateTimestampPrefix() {
        String prefix = GameLogic.generateTimestampPrefix();

        assertAll("Timestamp Prefix Tests",
                // Check the prefix
                () -> assertTrue(prefix.startsWith("TIME: "), "Prefix should start with 'TIME:'"),

                // Check format
                () -> assertTrue(prefix.matches("TIME: \\d{2}:\\d{2}:\\d{2}"),
                        "Format should be 'TIME: HH:mm:ss'")
        );
    }
}
