import java.net.*;
import java.io.*;
public class HelloServer {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(Integer.getInteger("port", 8080));
             Socket s = server.accept()) {
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            System.out.println(in.readLine());
            out.println("Hello Client");
        }
    }
}
