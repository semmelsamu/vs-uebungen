package ue_datacenter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Worker implements Runnable {
    
    private Socket socket;
    
    public Worker(Socket socket) {
        this.socket = socket;
    }
    
    public void run() {
        
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream());
            
            try {
                String result = handleRequest(reader);
                writer.println("OK " + result);
                System.out.println("OK " + result);
            } catch (Exception e) {
                writer.println("ERROR " + e.getMessage());
                System.out.println("ERROR " + e.getMessage());
            } finally {
                writer.flush();
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        } 
    }
    
    private String handleRequest(BufferedReader reader) throws Exception {
        String method = reader.readLine();
        
        switch (method) {
            case "ADD":
                return handleAdd(reader);
            default:
                throw new IllegalArgumentException("Unknown Method");
        }
    }
    
    private String handleAdd(BufferedReader reader) throws IOException, InterruptedException {
        int a = Integer.parseInt(reader.readLine());
        int b = Integer.parseInt(reader.readLine());
        
        // Simulate demanding calculation
        Thread.sleep(500 + a * 100 + b * 100);
        
        return Integer.toString(a + b);
    }
}
