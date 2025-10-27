package ex02_2;

import java.util.Random;

public class Time {
    public static void sleep(int maxMillis) {
        try {
            Thread.sleep(new Random().nextInt(maxMillis));
        } catch (InterruptedException e) {
        }
    }
}
