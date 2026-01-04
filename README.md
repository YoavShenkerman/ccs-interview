# ccs_interview
Yoav Shenkerman


# 🎮 Multiplayer Code Breaker Game

A real-time, turn-based multiplayer game built with **Java Sockets**, **Multithreading**, and **Docker**. The game features a dynamic host system where the first player to join decides the game capacity, and a broadcast mechanism to keep all players synced.

## ✨ Features
* **Dynamic Multiplayer:** The first player to connect acts as the "Host" and sets the number of players.
* **Turn-Based Logic:** Synchronization ensures only one player guesses at a time.
* **Real-Time Updates:** Uses a dedicated listener thread on the client side to receive server broadcasts instantly (non-blocking communication).
* **Endless Rounds:** New codes are generated immediately after a win, allowing continuous play until a player types `end`.
* **Dockerized:** Easily deploy the game server in a containerized environment.

---

## 📋 Pre-requisites
Ensure you have the following installed:
* **Docker Desktop** (to run the game server)
* **Java JDK 21** (to run the game clients)
* **Git** (to clone the repository)

---

## 🚀 Deployment & Usage

### 1. Clone the Repository
```bash
git clone <your-repository-url>
cd css-interview/JAVA
```

### 2. Build the Docker Image
```bash
docker build -t breakout-server
```

# 3. Run the Game Server
```bash
docker run -it -p 8080:8080 breakout-server
```
The server will start and wait for the Host (Player 1) to configure the session.

🕹 How to Play
Open a separate terminal window for each player and follow these steps:

Step 1: Navigate to the Compiled Classes
Navigate to your project's production folder (where the .class files are located):
```bash
cd out/production/css-interview
```

Step 2: Start the Client
Run the following command for each player:
```bash
java client.GameClient
```

Step 3: Game Flow
Host Setup: The first player enters their name and defines the number of players (e.g., 2).

Joining: Subsequent players enter their names. The server notifies everyone when the game is full.

Guessing: Players take turns guessing the 4-digit secret code.

Broadcasts: Every player sees the results of other players' guesses in real-time.

New Rounds: When a player wins, a new secret code is generated automatically for a fresh round.

Quit: Type exit or end to leave the game.


