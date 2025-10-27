package ex01_a;

import java.util.Random;

public class Util {
    /**
     * Waits a random amount of seconds
     * @throws InterruptedException
     */
    public static void waitSomeTime() throws InterruptedException {
        int seconds = new Random().nextInt(10);
        Thread.sleep(seconds * 1000);
    }
}
