package hangman;

import java.util.*;

public class HangmanGame {
    private static final String[] WORDS = {"java", "object", "package", "inheritance", "polymorphism"};
    private static final int MAX_LIVES = 6;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String word = WORDS[random.nextInt(WORDS.length)];
        char[] guessed = new char[word.length()];
        Arrays.fill(guessed, '_');

        int lives = MAX_LIVES;
        Set<Character> usedLetters = new HashSet<>();

        System.out.println("Добро пожаловать в игру Виселица!");
        while (lives > 0) {
            System.out.println("Слово: " + String.valueOf(guessed));
            System.out.println("Осталось жизней: " + lives);
            System.out.print("Введите букву: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if (usedLetters.contains(guess)) {
                System.out.println("Эта буква уже была использована.");
                continue;
            }
            usedLetters.add(guess);

            if (word.indexOf(guess) >= 0) {
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        guessed[i] = guess;
                    }
                }
                if (String.valueOf(guessed).equals(word)) {
                    System.out.println("Поздравляем! Вы угадали слово: " + word);
                    return;
                }
            } else {
                lives--;
                System.out.println("Такой буквы нет в слове.");
            }
        }
        System.out.println("Вы проиграли! Загаданное слово было: " + word);
    }
}