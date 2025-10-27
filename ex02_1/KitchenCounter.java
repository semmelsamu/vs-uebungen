package ex02_1;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class KitchenCounter {
    
    int amount;
    int max;
    
    Lock monitor = new ReentrantLock();
    
    Condition putCondition = monitor.newCondition();
    Condition takeCondition = monitor.newCondition();
    
    public KitchenCounter(int max) {
        this.max = max;
        this.amount = 0;
    }
    
    public void put() {
        try {
            monitor.lock();
            
            while(amount >= max) {
                System.out.println("    Waiting PUT " + this.amount);
                putCondition.await();
            }

            System.out.println("PUT ====>  " + this.amount);
            this.amount++;
            
            takeCondition.signal();
        }
        catch (InterruptedException e) {
        } finally {
            monitor.unlock();
        }
    }
    
    public void take() {
        try {
            monitor.lock();
            
            while(amount <= 0) {
                System.out.println("    Waiting TAKE " + this.amount);
                takeCondition.await();
            }

            System.out.println("TAKE <===  " + this.amount);
            this.amount--;
            
            putCondition.signal();
        }
        catch (InterruptedException e) {
        } finally {
            monitor.unlock();
        }
    }
}
