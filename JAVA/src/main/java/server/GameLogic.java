package server;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class GameLogic {
    private static volatile int SECRET_CODE;
    private final Random random = new Random();


    protected int getSecretCode() {
        return SECRET_CODE;
    }
    public static int validateGuess(String input) {
        int guess;

        // Try parsing the input to int
        try {
            guess = Integer.parseInt(input.trim());
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid Guess, the guess should be a 4 digit number.");
            return -1;
        }

        // Check its a 4 digit number
        if (guess < 1000 || guess > 9999) {
            System.out.println("Invalid Guess, the guess should be a 4 digit number.");
            return -1;
        }

        return guess; // Good Request
    }

    // Check if the guess is a palindrome
    // input should be exactly 4 digit number
    private boolean isPalindrome(int input) {
        int first = input / 1000;
        int sec = (input / 100) % 10;
        int third = (input / 10) % 10;
        int fourth = input % 10;

        return (first == fourth) && (sec == third);
    }

    private int sumDigits(int input) {
        int sum = String.valueOf(input)
                .chars()
                .map(Character::getNumericValue)
                .sum();

        return sum;
    }

    private int reverseNum(int input) {
        int reversed = 0;

        while (input != 0) {
            int digit = input % 10;
            reversed = reversed * 10 + digit;
            input = input / 10;
        }

        while (reversed < 1000) {
            reversed += 1000;
        }

        return reversed;
    }

    private int incrementDigits(int input) {
        int first = input / 1000;
        int sec = (input / 100) % 10;
        int third = (input / 10) % 10;
        int fourth = input % 10;

        first = (first + 1) % 10;
        sec = (sec + 1) % 10;
        third = (third + 1) % 10;
        fourth = (fourth + 1) % 10;

        if (first == 0) first += 1;

        int num = (first * 1000) + (sec * 100) + (third * 10) + fourth;

        return num;
    }


    public int generateSecretCode() {
        int min = 1000;
        int max = 9999;
        int randomNum = random.nextInt(max - min + 1) + min;

        SECRET_CODE = processCodeLogic(randomNum);
        return SECRET_CODE;
    }

    protected int processCodeLogic(int seedNumber) {
        int currNum = seedNumber;
        int sum = sumDigits(currNum);

        // Check if the sum of the digits is even/odd
        if (sum % 2 == 0) {
            currNum = reverseNum(currNum);
        }
        else {
            currNum = incrementDigits(currNum);
        }

        // Check if the number is a palindrome
        int fnlNum = isPalindrome(currNum) ? 7777 : currNum;
        System.out.println("The final modified number is: " + fnlNum);

        return fnlNum;
    }

    // GenerateTimestampPrefix generates a textual prefix containing the current time
    public static String generateTimestampPrefix() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String timestamp = LocalDateTime.now().format(formatter);
        String prefix = "TIME: " + timestamp;
        return prefix;
    }
}

