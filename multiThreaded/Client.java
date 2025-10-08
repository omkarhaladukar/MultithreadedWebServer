import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    // Runnable that connects to the server, sends a message, and reads response
    public Runnable getRunnable() {
        return () -> {
            int port = 8010;

            try {
                InetAddress address = InetAddress.getByName("localhost");

                try (Socket socket = new Socket(address, port);
                     PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true); // auto-flush
                     BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                    System.out.println("Connected to server: " + socket.getInetAddress());

                    // Send message to server
                    toSocket.println("Hello from the client!");

                    // Read and display server response
                    String response = fromSocket.readLine();
                    if (response != null) {
                        System.out.println("Response from server: " + response);
                    } else {
                        System.out.println("No response received from server.");
                    }

                }

            } catch (IOException e) {
                System.err.println("Error in client thread: " + e.getMessage());
            }
        };
    }

    public static void main(String[] args) {
        Client client = new Client();

        // Launch multiple concurrent clients
        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(client.getRunnable());
            thread.setName("ClientThread-" + i);
            thread.start();

            // Optional small delay for readability and smoother startup
            try {
                Thread.sleep(50);
            } catch (InterruptedException ignored) {}
        }
    }
}
