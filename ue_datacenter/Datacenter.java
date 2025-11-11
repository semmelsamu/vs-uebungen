package ue_datacenter;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Datacenter extends Thread {
    
    private int port;
    private ExecutorService workers;
    
    public static void main(String[] args) throws Exception {
        new Datacenter(Integer.parseInt(args[0]), Integer.parseInt(args[1])).run();
    }
    
    public Datacenter(int port, int workers) {
        this.port = port;
        this.workers = Executors.newFixedThreadPool(workers);
    }
    
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Listening on Port " + port);
            
            while (true) {
                try {
                    Socket socket = serverSocket.accept();
                    this.workers.execute(new Worker(socket));
                    
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
