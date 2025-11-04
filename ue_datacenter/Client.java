package ue_datacenter;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Random;

public class Client implements Runnable {
    
    private Socket socket;
    
    public static void main(String[] args) throws Exception {
        new Client(args[0], Integer.parseInt(args[1])).run();
    }
    
    public Client(String hostname, int port) throws Exception {
        this.socket = new Socket(hostname, port);
    }
    
    public void run() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream());
            
            int a = new Random().nextInt(10);
            int b = new Random().nextInt(10);
            
            System.out.println("Requesting " + a + " + " + b + "...");
            
            writer.println("ADD");
            writer.println(a);
            writer.println(b);
            writer.flush();
            
            String[] response = reader.readLine().split(" ");
            
            if(!response[0].equals("OK")) {
                throw new RuntimeException("Response is not OK");
            }
            
            System.out.println("Success! Result: " + response[1]);
            
            Thread.sleep(1000);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
