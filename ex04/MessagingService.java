package ex04;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MessagingService {
    
    public static void main(String[] args) {
        System.out.println("Starting Messaging Service on Port " + args[0]); 
        new MessagingService(Integer.parseInt(args[0]));
    }
    
    public MessagingService(int port) {
        MessageStore messageStore = new MessageStore();
        ExecutorService threadpool = Executors.newFixedThreadPool(5);
        
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while(true) {
                try {
                    Socket s = serverSocket.accept();
                    System.out.println("New connection");
                    threadpool.execute(new ClientRequest(s, messageStore));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
