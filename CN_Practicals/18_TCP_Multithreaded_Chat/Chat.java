import java.net.*;
import java.io.*;
import java.util.*;
public class Chat {
    static void start(Socket s) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Thread receiver = new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null)
                    System.out.println("Peer: " + msg);
                System.out.println("Peer disconnected. Type exit to close.");
            } catch (IOException e) { }
        });
        receiver.setDaemon(true);
        receiver.start();
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String msg = sc.nextLine();
            if (msg.equals("exit")) break;
            out.println(msg);
        }
    }
}
