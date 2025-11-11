package ex04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class ClientRequest implements Runnable {
    
    private Socket socket;
    private MessageStore messageStore;
    
    public ClientRequest(Socket socket, MessageStore messageStore) throws IOException {
        this.socket = socket;
        this.messageStore = messageStore;
    }
    
    public void run() {
        try {
            InputStream in = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            
            OutputStream out = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(out);
            
            processRequest(reader, writer);
            
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void processRequest(BufferedReader reader, PrintWriter writer) throws IOException {
        String method = reader.readLine();
        
        try {
            switch (method) {
                case "REGISTER":
                    register(reader, writer);
                    break;
                    
                case "SEND":
                    send(reader, writer);
                    break;
                    
                case "GET":
                    get(reader, writer);
                    break;
                    
                default:
                    throw new RuntimeException("Method " + method + " is unknown");
            }
            
            writer.println("OK");
        } catch (Exception e) {
            writer.println("ERROR " + e.getMessage());
            e.printStackTrace();
        } finally {
            writer.flush();
        }
        
    }
    
    private void register(BufferedReader reader, PrintWriter writer) throws IOException {
        String username = reader.readLine();
        
        messageStore.register(username);
        
        System.out.println("Successfully registered " + username);
    }
    
    private void send(BufferedReader reader, PrintWriter writer) throws IOException {
        String sender = reader.readLine();
        String receiver = reader.readLine();
        String content = reader.readLine();
        
        Message message = new Message(sender, receiver, content);
        
        messageStore.store(message);
        
        System.out.println("Successfully sent message to " + receiver);
    }
    
    private void get(BufferedReader reader, PrintWriter writer) throws IOException {
        String username = reader.readLine();
        
        List<Message> messages = messageStore.get(username);
        
        writer.println("MESSAGES " + messages.size());
        
        messages.forEach(message -> { 
            writer.println(message.sender());
            writer.println(message.content());
        });
        
        System.out.println("Successfully retrieved " + messages.size() + " messages");
    }
    
}
