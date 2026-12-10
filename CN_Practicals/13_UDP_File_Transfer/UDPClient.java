import java.net.*;
import java.io.*;
public class UDPClient {
    public static void main(String[] args) throws Exception {
        InetAddress ip = InetAddress.getByName(args.length > 0 ? args[0] : "localhost");
        String name = args.length > 1 ? args[1] : "sample_input.txt";
        int port = Integer.getInteger("port", 8080);
        try (DatagramSocket s = new DatagramSocket();
             FileInputStream file = new FileInputStream(name)) {
            byte[] buf = new byte[1024];
            int n;
            while ((n = file.read(buf)) != -1) {
                s.send(new DatagramPacket(buf, n, ip, port));
                Thread.sleep(2);
            }
            s.send(new DatagramPacket(new byte[0], 0, ip, port));
            System.out.println("File sent");
        }
    }
}
