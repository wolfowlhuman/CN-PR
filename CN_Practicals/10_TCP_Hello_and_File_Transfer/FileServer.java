import java.net.*;
import java.io.*;
public class FileServer {
    public static void main(String[] args) throws Exception {
        String name = args.length > 0 ? args[0] : "received.txt";
        try (ServerSocket server = new ServerSocket(Integer.getInteger("port", 8080));
             Socket s = server.accept();
             FileOutputStream file = new FileOutputStream(name)) {
            InputStream in = s.getInputStream();
            in.transferTo(file);
            System.out.println("File received: " + name);
        }
    }
}
