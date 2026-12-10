import java.net.*;
public class Client {
    public static void main(String[] args) throws Exception {
        String host = args.length > 0 ? args[0] : "localhost";
        try (Socket s = new Socket(host, Integer.getInteger("port", 8080))) {
            Chat.start(s);
        }
    }
}
