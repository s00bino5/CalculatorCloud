// Defines messages for client-server calculation communication
public class Protocol {

    public static final String OK = "RESPONSE OK";       // Success response
    public static final String ERROR = "RESPONSE ERROR"; // Error response

    // Build a calculation request
    public static String buildRequest(String op, double a, double b) {
        return "REQUEST CALC\nOperation: " + op + "\nOperand1: " + a + "\nOperand2: " + b + "\n";
    }

    // Build a successful response
    public static String buildResponseOK(double result) {
        return OK + "\nResult: " + result + "\n";
    }

    // Build an error response
    public static String buildResponseError(String type, String msg) {
        return ERROR + "\nType: " + type + "\nMessage: " + msg + "\n";
    }
}
