package ex02_1;

public class Student implements Runnable {
    
    KitchenCounter counter;
    String name;
    
    public Student(KitchenCounter counter, String name) {
        this.counter = counter;
        this.name = name;
    }
    
    public void run() {
        while(true) {
            counter.take();
            Time.sleep();
        }
    }
}
