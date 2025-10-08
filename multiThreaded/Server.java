import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {
        int port = 8010;
        System.out.println("Server starting on port: " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started and waiting for clients...");

            while (true) {
                Socket clientSocket = serverSocket.accept(); // blocking call
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                Thread thread = new Thread(() -> {
                    try (Socket socket = clientSocket;
                         PrintWriter toClient = new PrintWriter(socket.getOutputStream(), true)) {

                        toClient.println("Hello from the server!");
                        System.out.println("Sent greeting to: " + socket.getInetAddress());

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                thread.setName("ClientHandler-" + clientSocket.getPort());
                thread.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
