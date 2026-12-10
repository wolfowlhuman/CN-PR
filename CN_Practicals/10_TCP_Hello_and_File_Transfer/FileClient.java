import java.net.*;
import java.io.*;
public class FileClient {
    public static void main(String[] args) throws Exception {
        String host = args.length > 0 ? args[0] : "localhost";
        String name = args.length > 1 ? args[1] : "sample_input.txt";
        try (FileInputStream file = new FileInputStream(name);
             Socket s = new Socket(host, Integer.getInteger("port", 8080))) {
            OutputStream out = s.getOutputStream();
            file.transferTo(out);
            System.out.println("File sent: " + name);
        }
    }
}
