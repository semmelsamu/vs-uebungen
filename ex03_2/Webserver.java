package ex03_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Webserver {
    public static void main(String[] args) {
        System.out.println("Starting Webserver on Port " + args[0]); 
        new Webserver(Integer.parseInt(args[0]));
    }
    
    public Webserver(int port) {
        ExecutorService threadpool = Executors.newFixedThreadPool(5);
        
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while(true) {
                try {
                    Socket s = serverSocket.accept();
                    threadpool.execute(new RequestHandler(s));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
