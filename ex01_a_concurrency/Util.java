package ex01_a_concurrency;

import java.util.Random;

public class Util {
    /**
     * Waits a random amount of seconds
     * @throws InterruptedException
     */
    public static void waitSomeTime() throws InterruptedException {
        int seconds = new Random().nextInt(1000);
        Thread.sleep(seconds);
    }
}
