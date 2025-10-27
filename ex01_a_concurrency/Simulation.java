package ex01_a_concurrency;

public class Simulation {
    
    private static final int SPACES = 10;
    private static final int CARS = 20;
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting simulation...");
        runSimulation();
    }
    
    public static void runSimulation() throws InterruptedException {
        ParkingGarage parkingGarage = new ParkingGarage(SPACES);
        
        for(int i = 0; i < CARS; i++) {
            new Car(String.valueOf(i), parkingGarage).start();
        }
        
        Thread.sleep(30 * 1000);
        
        System.out.println("Simulation ended");
    }
}
