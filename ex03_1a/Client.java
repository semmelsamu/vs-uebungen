package ex03_1a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        System.out.println("Starting Client on Host " + args[0] + " on Port " + args[1]);
        new Client(args[0], Integer.parseInt(args[1]));
    }
    
    public Client(String hostname, int port) {
        try {
            Socket s = new Socket(hostname, port);
                    
            InputStream in = s.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            
            OutputStream out = s.getOutputStream();
            PrintWriter writer = new PrintWriter(out);
            
            Scanner scanner = new Scanner(System.in);
            
            while (true) {
                System.out.print("> ");
                
                String input = scanner.nextLine();
                writer.println(input);
                writer.flush();
                
                System.out.println(reader.readLine());
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
