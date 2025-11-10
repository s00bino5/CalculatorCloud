import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class Server {
    private static final int DEFAULT_PORT = 1234;
    private static final int THREAD_POOL_SIZE = 5;

    public static void main(String[] args) {
        int port = DEFAULT_PORT;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server running on port " + port);
            ExecutorService pool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());
                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            System.err.println("Server Error: " + e.getMessage());
        }
    }
}
