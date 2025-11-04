package ex03_1a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        System.out.println("Starting Server on Port " + args[0]);
        new Server(Integer.parseInt(args[0]));
    }
    
    public Server(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            
            while(true) {
                try {
                    Socket s = serverSocket.accept();
                    
                    InputStream in = s.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(in));
                    
                    OutputStream out = s.getOutputStream();
                    PrintWriter writer = new PrintWriter(out);
                    
                    writer.println("Hello from Server");
                    writer.flush();
                    
                    System.out.println(reader.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
