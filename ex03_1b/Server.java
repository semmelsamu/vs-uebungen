package ex03_1b;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
    public static void main(String[] args) {
        System.out.println("Starting Server on Port " + args[0]);
        new Server(Integer.parseInt(args[0]));
    }
    
    public Server(int port) {
        try {
            DatagramSocket serverSocket = new DatagramSocket(port);
            System.out.println("Server gestartet auf Port " + port);

            byte[] receiveData = new byte[100];

            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                serverSocket.receive(receivePacket);
                String message = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println(message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
