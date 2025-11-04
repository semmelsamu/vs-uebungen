package ex03_1b;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        System.out.println("Starting Client on Host " + args[0] + " on Port " + args[1]);
        new Client(args[0], Integer.parseInt(args[1]));
    }
    
    public Client(String hostname, int port) {
        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName(hostname);
            
            Scanner scanner = new Scanner(System.in);
            
            while (true) {
                byte[] sendData = scanner.nextLine().getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, port);
                clientSocket.send(sendPacket);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
