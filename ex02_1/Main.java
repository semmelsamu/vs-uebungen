package ex02_1;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        runSimulation();
        Thread.sleep(30 * 1000);
    }
    
    public static void runSimulation() {
        KitchenCounter theke = new KitchenCounter(4);
        
        new Thread( new Waiter(theke, "Kellner-1") ).start();
        new Thread( new Waiter(theke, "Kellner-2") ).start();
        
        for(int i=1; i<=8; i++)
            new Thread( new Student(theke, "Student-"+i) ).start();
    }
}
