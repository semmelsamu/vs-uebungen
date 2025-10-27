package ex01_c;

import ex01_a.Util;

public class Manufacturer extends Thread {
    private Warehouse warehouse;
    
    public Manufacturer(Warehouse warehouse) {
        this.warehouse = warehouse;
    }
    
    @Override
    public void run() {
        int counter = 0;
        
        try {
            while(true) {
                warehouse.add(new Car(String.valueOf(counter++)));
                Util.waitSomeTime();
            }
        } 
        catch(InterruptedException e) {
            //
        }
    }
}
