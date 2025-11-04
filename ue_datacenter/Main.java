package ue_datacenter;

public class Main {
    
    public static void main(String args[]) throws Exception {
        Datacenter datacenter = new Datacenter(4000, 5);
        datacenter.run();
        
        for (int i = 0; i < 50; i++) {
            new Thread(new Client("localhost", 4000)).start();;
        }
    }
    
}
