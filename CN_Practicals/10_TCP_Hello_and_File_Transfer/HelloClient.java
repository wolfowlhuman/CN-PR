import java.net.*;
import java.io.*;
public class HelloClient {
    public static void main(String[] args) throws Exception {
        String host = args.length > 0 ? args[0] : "localhost";
        try (Socket s = new Socket(host, Integer.getInteger("port", 8080))) {
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            out.println("Hello Server");
            System.out.println(in.readLine());
        }
    }
}
