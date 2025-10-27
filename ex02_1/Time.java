package ex02_1;

import java.util.Random;

public class Time {
    public static void sleep() {
        try {
            Thread.sleep(new Random().nextInt(1000));
        } catch (InterruptedException e) {
        }
    }
}
