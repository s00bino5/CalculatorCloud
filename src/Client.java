import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    private static final String DEFAULT_HOST = "localhost";
    private static final int DEFAULT_PORT = 1234;

    public static void main(String[] args) {
        String host = DEFAULT_HOST;
        int port = DEFAULT_PORT;

        // Load server info from file
        try (Scanner fileScanner = new Scanner(new File("server_info.dat"))) {
            if (fileScanner.hasNext()) host = fileScanner.next();
            if (fileScanner.hasNextInt()) port = fileScanner.nextInt();
        } catch (FileNotFoundException e) {
            System.out.println("server_info.dat not found. Using default (localhost:1234)");
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Connected to server " + host + ":" + port);

        while (true) {
            System.out.print("Enter operation (ADD/SUB/MUL/DIV) or EXIT: ");
            String op = sc.next().toUpperCase();
            if (op.equals("EXIT")) break;

            System.out.print("Enter first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            String request = Protocol.buildRequest(op, a, b);

            try (Socket socket = new Socket(host, port);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                out.println(request);
                out.println(); // end of message

                String line;
                System.out.println("---- Response from Server ----");
                while ((line = in.readLine()) != null) {
                    System.out.println(line);
                }

            } catch (IOException e) {
                System.err.println("Connection error: " + e.getMessage());
            }
        }

        System.out.println("Client closed.");
    }
}
