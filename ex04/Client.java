package ex04;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        System.out.println("Starting Client on " + args[0] + ":" + args[1]); 
        new Client(args[0], Integer.parseInt(args[1]));
    }
    
    public Client(String hostname, int port) throws Exception {
        Socket socket = new Socket(hostname, port);
        
        InputStream in = socket.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        
        OutputStream out = socket.getOutputStream();
        PrintWriter writer = new PrintWriter(out);
        
        Scanner scanner = new Scanner(System.in);
        
        new Thread(new Runnable() {
            public void run() {
                String input = scanner.nextLine();
                writer.println(input);
                writer.flush();
            }
        }).start();
        
        new Thread(new Runnable() {
            public void run() {
                try {
                    String response;
                    while((response = reader.readLine()) != null) {
                        System.out.println("[SERVER] " + response);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
