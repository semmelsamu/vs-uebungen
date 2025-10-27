package ex01_a;

public class ParkingGarage {
    private int maxSpaces;
    private int occupiedSpaces = 0;
    
    public ParkingGarage(int maxSpaces) {
        this.maxSpaces = maxSpaces;
        System.out.println("Parking garage created with max " + maxSpaces + " spaces");
    }
    
    public synchronized void enter(Car car) throws InterruptedException {
        while(!(occupiedSpaces < maxSpaces)) {
            System.out.println("    ⏳ ==> " + car);
            wait();
        }
        
        System.out.println("==> " + car);
        occupiedSpaces++;
        notifyAll();
    }
    
    public synchronized void exit(Car car) throws InterruptedException {
        while(!(occupiedSpaces >= 2)) {
            System.out.println("    ⏳ <== " + car);
            wait();
        }
        
        System.out.println("<== " + car);
        occupiedSpaces--;
        notifyAll();
    }
}
