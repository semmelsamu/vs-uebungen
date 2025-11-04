package ex03_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class RequestHandler implements Runnable {
    
    private Socket socket;
    
    public RequestHandler(Socket socket) {
        this.socket = socket;
    }
    
    public void run() {
        try {
            InputStream in = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            
            OutputStream out = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(out);
            
            String request = reader.readLine();
            
            System.out.println("Request received " + request);
            String method = request.split(" ")[0];
            
            if (!method.equals("GET")) {
                throw new RuntimeException("Method " + method + " is not implemented");
            }
            
            List<String> response = Files.readAllLines(Paths.get("./index.html"));
            
            writer.println("HTTP/1.1 200 OK");
            writer.println("Content-Type: text/html");
            
            writer.println();
            
            for (int i = 0; i < response.size(); i++) {
                writer.println(response.get(i));
            }
            
            writer.println();
            writer.flush();
            
            System.out.println("Response sent");
            
            socket.close();
            
            System.out.println("Socket closed");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
