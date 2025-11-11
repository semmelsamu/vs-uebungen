package ue_datacenter;

public class Main {
    
    public static void main(String args[]) throws Exception {
        new Datacenter(4000, 5).start();;
        
        for (int i = 0; i < 50; i++) {
            new Client("localhost", 4000).start();;
        }
    }
    
}
