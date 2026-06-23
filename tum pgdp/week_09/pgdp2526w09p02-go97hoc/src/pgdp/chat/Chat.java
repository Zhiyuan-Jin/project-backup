package pgdp.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

import static pgdp.PinguLib.readString;
import static pgdp.PinguLib.write;

public class Chat {

    private Socket sock;
    private boolean isServer;
    private boolean initializationSuccessful;

    public static void main(String[] args) {
        new Chat().run();
    }

    public void run() {
        initializationSuccessful = false;
        initializeConnection();
        if (!initializationSuccessful) {
            return;
        }

        try (BufferedReader in = new BufferedReader(new InputStreamReader(sock.getInputStream()));
             PrintWriter out = new PrintWriter(sock.getOutputStream(), true)) {
            if (isServer) {
                write("Verbindung hergestellt! Du kannst nun etwas senden.");
            } else {
                write("Verbindung hergestellt! Erwarte Nachricht vom Server.");
            }
            chatInTurns(out, in);
            write("Beenden.");

        } catch (IOException e) {
            write("Verbindungsfehler, Beenden.");
        } finally {
            terminateConnection();
        }
    }

    private void initializeConnection() {
        while (true) {
            write("Gib <port> an, um den Chatserver zu starten oder "
                    + "<host>:<port>, um dich mit einem laufenden Server zu verbinden.");
            write("Gib zum Beenden exit ein");
            String input = readString("");
            if (input.equals("exit")) {
                System.out.println("Beenden.");
                return;
            }

            try {
                if (isServerInput(input)) {
                    int port = Integer.parseInt(input);
                    startServer(port);
                } else {
                    String host = getHost(input);
                    int port = getPort(input);
                    connectToServer(host, port);
                }
                break;
            } catch (NumberFormatException e) {
                write("Port ungültig/keine Zahl, versuche es erneut!");
            } catch (UnknownHostException e) {
                write("Host unbekannt, versuche es erneut!");
            } catch (BindException e) {
                write("Port Binding fehlgeschlagen, Prozess läuft bereits?");
            } catch (ConnectException e) {
                write("Verbindung abgelehnt, versuche es erneut!");
            } catch (IOException e) {
                write("Ein-/Ausgabefehler, versuche es erneut!");
            }
        }
        initializationSuccessful = true;
    }

    private void startServer(int port) throws IOException {
        // TODO
        // 1. Create a ServerSocket on the given port and accept a connection.
        // 2. Set the field sock to the accepted socket and isServer to true.
        // 3. Close the ServerSocket, we do not want to accept more connections.
    }

    private void connectToServer(String host, int port) throws IOException {
        // TODO
        // 1. Create a Socket to the given host and port.
        // 2. Set the field sock to the created socket and isServer to false.
    }

    private void chatInTurns(PrintWriter out, BufferedReader in) throws IOException {
        boolean ourTurn = isServer;
        while (true) {
            if (ourTurn) {
                // TODO
                // 1. Read a line from the console and send it to the other side.
                // 2. If the line is "exit", send it to the other side and break the loop.
            } else {
                // TODO
                // 1. Read a line from the other side and print it to the console.
                // 2. If the line is "exit", break the loop.
            }
            ourTurn = !ourTurn;
        }
    }

    private void terminateConnection() {
        // TODO
        // 1. Terminate the connection by closing the socket.
    }

    private static boolean isServerInput(String input) {
        return !input.contains(":");
    }

    private static String getHost(String input) {
        return input.substring(0, input.indexOf(':'));
    }

    private static int getPort(String input) throws NumberFormatException {
        return Integer.parseInt(input.substring(input.indexOf(':') + 1));
    }

}
