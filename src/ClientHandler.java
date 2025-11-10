import java.io.*;
import java.net.*;
import java.util.StringTokenizer;

public class ClientHandler implements Runnable {
    private Socket socket;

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
            boolean valid = true;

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
                double result = calculate(operation, op1, op2);
                response = Protocol.buildResponseOK(result);
            } catch (IllegalArgumentException e) {
                response = Protocol.buildResponseError("InvalidOperation", e.getMessage());
            } catch (ArithmeticException e) {
                response = Protocol.buildResponseError("DivideByZero", e.getMessage());
            }

            out.println(response);
            socket.close();
        } catch (Exception e) {
            System.err.println("ClientHandler Error: " + e.getMessage());
        }
    }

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
