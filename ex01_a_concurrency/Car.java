package ex01_a_concurrency;

public class Car extends Thread {
    private String name;
    private ParkingGarage parkingGarage;
    
    public Car(String name, ParkingGarage parkingGarage) {
        this.name = name;
        this.parkingGarage = parkingGarage;
        
        setDaemon(true);
    }
    
    @Override
    public void run() {
        try {
            while(true) {
                parkingGarage.enter(this);
                Util.waitSomeTime();
                parkingGarage.exit(this);
                Util.waitSomeTime();
            }
        }
        catch(InterruptedException e) {
            System.out.println("⚡ Interrupted " + name);
        }
    }
    
    public String toString() {
        return name;
    }
}
