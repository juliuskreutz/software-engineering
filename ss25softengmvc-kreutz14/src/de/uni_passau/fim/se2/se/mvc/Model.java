package de.uni_passau.fim.se2.se.mvc;

import java.util.Random;

/**
 * The game logic of the dice-guess-game
 */
public class Model {
    private int randomNumber;
    private int numberOfTries;

    public Model() {
        dice();
    }

    public Correctness check(int num) throws IllegalArgumentException {
        if (num < 1 || num > 100) {
            throw new IllegalArgumentException("Number has to be between 1 and 100");
        }

        numberOfTries++;

        if (num < randomNumber) {
            return Correctness.SMALL;
        } else if (num > randomNumber) {
            return Correctness.LARGE;
        } else {
            return Correctness.CORRECT;
        }
    }

    public void dice() {
        randomNumber = new Random().nextInt(100) + 1;
        numberOfTries = 0;
    }

    public int getNumberOfTries() {
        return numberOfTries;
    }

    int getRandomNumber() {
        return randomNumber;
    }
}
