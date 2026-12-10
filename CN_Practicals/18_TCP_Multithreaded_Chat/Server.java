import java.net.*;
public class Server {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(Integer.getInteger("port", 8080));
             Socket s = server.accept()) {
            Chat.start(s);
        }
    }
}
