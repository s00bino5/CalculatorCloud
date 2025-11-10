import java.io.*;
import java.net.*;
import java.util.StringTokenizer;

// Handles a single client connection in a separate thread
public class ClientHandler implements Runnable {
    private Socket socket;

    // Constructor takes the connected client socket
    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String line;
            String operation = null;
            double op1 = 0, op2 = 0;

            // Read and parse client request
            while ((line = in.readLine()) != null && !line.isEmpty()) {
                if (line.startsWith("Operation:")) {
                    operation = line.split(":")[1].trim();
                } else if (line.startsWith("Operand1:")) {
                    op1 = Double.parseDouble(line.split(":")[1].trim());
                } else if (line.startsWith("Operand2:")) {
                    op2 = Double.parseDouble(line.split(":")[1].trim());
                }
            }

            String response;
            try {
                // Perform calculation
                double result = calculate(operation, op1, op2);
                response = Protocol.buildResponseOK(result);
            } catch (IllegalArgumentException e) {
                response = Protocol.buildResponseError("InvalidOperation", e.getMessage());
            } catch (ArithmeticException e) {
                response = Protocol.buildResponseError("DivideByZero", e.getMessage());
            }

            // Send response to client and close socket
            out.println(response);
            socket.close();
        } catch (Exception e) {
            System.err.println("ClientHandler Error: " + e.getMessage());
        }
    }

    // Calculate result based on operation
    private double calculate(String op, double a, double b) {
        switch (op.toUpperCase()) {
            case "ADD": return a + b;
            case "SUB": return a - b;
            case "MUL": return a * b;
            case "DIV":
                if (b == 0) throw new ArithmeticException("Cannot divide by zero");
                return a / b;
            default:
                throw new IllegalArgumentException("Unsupported operation: " + op);
        }
    }
}
