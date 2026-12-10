import java.net.*;
import java.io.*;
import java.util.*;
public class CalculatorClient {
    public static void main(String[] args) throws Exception {
        String host = args.length > 0 ? args[0] : "localhost";
        try (Socket s = new Socket(host, Integer.getInteger("port", 8080))) {
            Scanner keyboard = new Scanner(System.in);
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            System.out.print("Enter expression: ");
            out.println(keyboard.nextLine());
            System.out.println("Result: " + in.readLine());
        }
    }
}
