package ex02_1;

public class Waiter implements Runnable {
    
    KitchenCounter counter;
    String name;
    
    public Waiter(KitchenCounter counter, String name) {
        this.counter = counter;
        this.name = name;
    }
    
    public void run() {
        while(true) {
            counter.put();
            Time.sleep();
        }
    }
}
