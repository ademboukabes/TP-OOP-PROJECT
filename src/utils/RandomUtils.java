package utils;

import java.util.Random;

public class RandomUtils {
    private static final Random random = new Random();

    public static int getRandomInt(int min, int max) {
        if (min >= max) return min;
        return random.nextInt((max - min) + 1) + min;
    }

    public static boolean chance(int percentage) {
        return random.nextInt(100) < percentage;
    }
}
