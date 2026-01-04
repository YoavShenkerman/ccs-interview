package client;

import java.io.*;
import java.net.*;

public class GameClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Connected to Game Server");

            Thread listenerThread = new Thread(() -> {
                try {
                    String serverResponse;
                    while ((serverResponse = in.readLine()) != null) {
                        System.out.println("\n" + serverResponse);
                        System.out.print("> ");
                    }
                } catch (IOException e) {
                    System.out.println("Connection lost.");
                }
            });
            listenerThread.setDaemon(true);
            listenerThread.start();

            String userInputLine;
            while ((userInputLine = userInput.readLine()) != null) {
                out.println(userInputLine);
                if ("exit".equalsIgnoreCase(userInputLine)) break;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}