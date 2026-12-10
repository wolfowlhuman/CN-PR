import java.net.*;
import java.io.*;
import java.util.*;
public class CalculatorServer {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(Integer.getInteger("port", 8080));
             Socket s = server.accept()) {
            Scanner in = new Scanner(s.getInputStream());
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            double a = in.nextDouble();
            String op = in.next();
            double rad = Math.toRadians(a);
            switch (op) {
                case "+": out.println(a + in.nextDouble()); break;
                case "-": out.println(a - in.nextDouble()); break;
                case "*": out.println(a * in.nextDouble()); break;
                case "/":
                    double b = in.nextDouble();
                    out.println(b == 0 ? "Undefined" : a / b); break;
                case "s": case "sin": out.println(Math.sin(rad)); break;
                case "c": case "cos": out.println(Math.cos(rad)); break;
                case "t": case "tan":
                    out.println(Math.abs(Math.cos(rad)) < 1e-10 ? "Undefined" : Math.tan(rad)); break;
                default: out.println("Invalid operation");
            }
        }
    }
}
