package server;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

class ClientHandler extends Thread {
    private final Socket clientSocket;
    private final GameLogic gameLogic;
    private PrintWriter out;
    private String playerName;

    private static final List<PrintWriter> allPlayers = new ArrayList<>();
    private static final List<String> playerNames = new ArrayList<>();
    private static int turnIndex = 0;
    private static int maxPlayers = -1;
    private static boolean gameStarted = false;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
        this.gameLogic = new GameLogic();
    }

    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
            this.out = new PrintWriter(clientSocket.getOutputStream(), true);

            out.println("Enter your name: ");
            this.playerName = in.readLine();

            synchronized (allPlayers) {
                if (gameStarted || (maxPlayers != -1 && allPlayers.size() >= maxPlayers)) {
                    out.println("Server Busy: Game in progress or full.");
                    return;
                }

                if (allPlayers.isEmpty()) {
                    out.println("You are the host! How many players for this game?");
                    try {
                        maxPlayers = Integer.parseInt(in.readLine().trim());
                    } catch (Exception e) { maxPlayers = 2; }
                }

                allPlayers.add(this.out);
                playerNames.add(this.playerName);
                broadcast("System: " + playerName + " joined. (" + allPlayers.size() + "/" + maxPlayers + ")");

                if (allPlayers.size() == maxPlayers) {
                    gameStarted = true;
                    broadcast("System: All connected! First turn: " + playerNames.get(0));
                }
            }

            String inputLine;
            int secretCode = gameLogic.getSecretCode();

            while ((inputLine = in.readLine()) != null) {
                String trimmedInput = inputLine.trim().toLowerCase();
                if ("end".equals(trimmedInput) || "exit".equals(trimmedInput)) {
                    broadcast("System: " + playerName + " quit the game. Closing connection...");
                    break;
                }
                synchronized (allPlayers) {
                    if (!gameStarted) {
                        out.println("Wait for more players...");
                        continue;
                    }
                    if (!playerNames.get(turnIndex).equals(playerName)) {
                        out.println("Not your turn! It's " + playerNames.get(turnIndex) + "'s turn.");
                        continue;
                    }
                }

                int guess = GameLogic.validateGuess(inputLine);
                if (guess == -1) {
                    out.println("Invalid input. 4 digits only.");
                    continue;
                }

                broadcast(GameLogic.generateTimestampPrefix() + " [" + playerName + "] guessed: " + inputLine);
                if (secretCode == guess) {
                    broadcast("--------------------------------------------------");
                    broadcast("BINGO! " + playerName + " won! The code was " + secretCode);
                    broadcast("Starting a NEW ROUND immediately... Good luck!");
                    broadcast("--------------------------------------------------");

                    secretCode = gameLogic.generateSecretCode();
                    synchronized (allPlayers) {
                        turnIndex = 0;
                        broadcast("New round started! It's " + playerNames.get(0) + "'s turn.");
                    }
                } else {
                    synchronized (allPlayers) {
                        turnIndex = (turnIndex + 1) % maxPlayers;
                        broadcast("Incorrect. Next turn: " + playerNames.get(turnIndex));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println(playerName + " disconnected.");
        } finally {
            cleanup();
        }
    }

    private void broadcast(String message) {
        synchronized (allPlayers) {
            for (PrintWriter p : allPlayers) {
                p.println(message);
            }
        }
    }

    private void resetGame() {
        synchronized (allPlayers) {
            gameStarted = false;
            maxPlayers = -1;
            turnIndex = 0;
        }
    }

    private void cleanup() {
        synchronized (allPlayers) {
            allPlayers.remove(this.out);
            playerNames.remove(this.playerName);
            if (allPlayers.isEmpty()) resetGame();
        }
        try { clientSocket.close(); } catch (IOException ignored) {}
    }
}