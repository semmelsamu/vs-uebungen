package ex01_c;

import ex01_a.Util;

public class Dealership extends Thread {
    private String name;
    private Warehouse warehouse;
    
    public Dealership(String name, Warehouse warehouse) {
        System.out.println("Dealership " + name + " created");
        this.name = name;
        this.warehouse = warehouse;
    }
    
    public String toString() {
        return name;
    }
    
    @Override
    public void run() {
        try {
            while(true) {
                warehouse.remove(this.name);
                Util.waitSomeTime();
            }
        } 
        catch(InterruptedException e) {
            //
        }
    }
}
