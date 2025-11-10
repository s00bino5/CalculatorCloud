
public class Protocol {
    public static final String OK = "RESPONSE OK";
    public static final String ERROR = "RESPONSE ERROR";

    public static String buildRequest(String op, double a, double b) {
        return "REQUEST CALC\nOperation: " + op + "\nOperand1: " + a + "\nOperand2: " + b + "\n";
    }

    public static String buildResponseOK(double result) {
        return OK + "\nResult: " + result + "\n";
    }

    public static String buildResponseError(String type, String msg) {
        return ERROR + "\nType: " + type + "\nMessage: " + msg + "\n";
    }
}
