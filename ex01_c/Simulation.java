package ex01_c;

public class Simulation {
    
    private static final int SPACES = 10;
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting simulation...");
        runSimulation();
    }
    
    public static void runSimulation() throws InterruptedException {
        Warehouse warehouse = new Warehouse(SPACES);
        
        new Manufacturer(warehouse).start();
        
        for(int i = 0; i < 5; i++) {
            new Dealership("Dealer " + i, warehouse).start();;
        }
        
        Thread.sleep(30 * 1000);
        
        System.out.println("Simulation ended");
    }
}
