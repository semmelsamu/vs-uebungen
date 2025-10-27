package ex01_c;

import java.util.ArrayDeque;
import java.util.Deque;

public class Warehouse {
    private int maxSpaces;
    private Deque<Car> cars;
    
    public Warehouse(int maxSpaces) {
        cars = new ArrayDeque<Car>();
        this.maxSpaces = maxSpaces;
        System.out.println("Warehouse created with max " + maxSpaces + " spaces");
    }
    
    public synchronized void add(Car car) throws InterruptedException {
        while(cars.size() == maxSpaces) {
            System.out.println("    ⏳ ==> " + car);
            wait();
        }
        
        cars.add(car);
        System.out.println("==> " + car);
        notifyAll();
    }
    
    public synchronized Car remove(String name) throws InterruptedException {
        while(cars.size() == 0) {
            System.out.println("    ⏳ <== " + name);
            wait();
        }
        
        Car car = cars.pollFirst();
        System.out.println("<== " + car);
        notifyAll();
        return car;
    }
}
