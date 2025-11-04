package ex03_1a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server implements Runnable {
    public static void main(String[] args) {
        System.out.println("Starting Server on Port " + args[0]);
        runServer(Integer.parseInt(args[0]));
    }
    
    public static void runServer(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            
            while (true) {
                try {
                    new Thread(new Server(serverSocket.accept())).start();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private Socket socket;
    
    public Server(Socket socket) {
        this.socket = socket;
    }
    
    public void run() {
        System.out.println("Connection opened");
        
        try {
            InputStream in = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            
            OutputStream out = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(out);
            
            String input;
            while((input = reader.readLine()) != null) {
                System.out.println("> " + input);
                writer.println("<Client> " + input);
                writer.flush();
            }
            
            System.out.println("Connection closed.");
            
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
