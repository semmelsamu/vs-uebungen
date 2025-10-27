package ex01_a_concurrency;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingGarage {
    private int maxSpaces;
    private int occupiedSpaces = 0;
    
    Lock monitor = new ReentrantLock();
    
    Condition enterCondition = monitor.newCondition();
    Condition exitCondition = monitor.newCondition();
    
    public ParkingGarage(int maxSpaces) {
        this.maxSpaces = maxSpaces;
        System.out.println("Parking garage created with max " + maxSpaces + " spaces");
    }
    
    public void enter(Car car) {
        try {
            monitor.lock();
            
            while (!(occupiedSpaces < maxSpaces)) {
                System.out.println("    ⏳ ==> " + car);
                enterCondition.await();
            }
            
            System.out.println("==> " + car);
            occupiedSpaces++;
            
            exitCondition.signal();
        } catch (InterruptedException e) {
        } finally {
            monitor.unlock();
        }
    }
    
    public void exit(Car car) {
        try {
            monitor.lock();
            
            while(!(occupiedSpaces >= 2)) {
                System.out.println("    ⏳ <== " + car);
                exitCondition.await();
            }
            
            System.out.println("<== " + car);
            occupiedSpaces--;
            
            enterCondition.signal();
        } catch (InterruptedException e) {
        } finally {
            monitor.unlock();
        }
    }
}
