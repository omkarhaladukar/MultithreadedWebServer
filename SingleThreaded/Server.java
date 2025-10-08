import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;


public class Server {

    public void run() {
        int port = 8010;
        try {
            ServerSocket socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
            while (true) {
                System.out.println("server listening on port" + port);
                Socket acceptedConnection = socket.accept();
                System.out.println("connection accepted from" + acceptedConnection.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
                BufferedReader FromClient = new BufferedReader(
                        new java.io.InputStreamReader(acceptedConnection.getInputStream()));
                toClient.println("Hello Form the server");
                toClient.close();
                FromClient.close();
                acceptedConnection.close();
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}