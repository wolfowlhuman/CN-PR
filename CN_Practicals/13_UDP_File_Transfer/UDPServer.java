import java.net.*;
import java.io.*;
public class UDPServer {
    public static void main(String[] args) throws Exception {
        String name = args.length > 0 ? args[0] : "received.txt";
        try (DatagramSocket s = new DatagramSocket(Integer.getInteger("port", 8080));
             FileOutputStream file = new FileOutputStream(name)) {
            s.setSoTimeout(30000);
            byte[] buf = new byte[1024];
            while (true) {
                DatagramPacket p = new DatagramPacket(buf, buf.length);
                s.receive(p);
                if (p.getLength() == 0) break;
                file.write(p.getData(), 0, p.getLength());
            }
            System.out.println("File received; verify hash");
        }
    }
}
