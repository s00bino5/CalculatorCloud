import java.io.*;
import java.net.*;
import java.util.concurrent.*;

// Simple multi-threaded calculation server
public class Server {
    private static final int DEFAULT_PORT = 1234;       // Default server port
    private static final int THREAD_POOL_SIZE = 5;      // Number of threads in the pool

    public static void main(String[] args) {
        int port = DEFAULT_PORT;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server running on port " + port);

            // Create a fixed thread pool to handle multiple clients
            ExecutorService pool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);

            // Accept clients indefinitely
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // Handle client in a separate thread
                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            System.err.println("Server Error: " + e.getMessage());
        }
    }
}
