import java.net.*;
import java.util.*;
import java.nio.charset.StandardCharsets;
public class UDPChat {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter local and remote ports: ");
        int local = sc.nextInt(), remote = sc.nextInt();
        sc.nextLine();
        InetAddress ip = InetAddress.getByName(args.length > 0 ? args[0] : "localhost");
        try (DatagramSocket s = new DatagramSocket(local)) {
            Thread receiver = new Thread(() -> {
                try {
                    while (true) {
                        byte[] buf = new byte[1024];
                        DatagramPacket p = new DatagramPacket(buf, buf.length);
                        s.receive(p);
                        System.out.println("Peer: " + new String(buf, 0, p.getLength(), StandardCharsets.UTF_8));
                    }
                } catch (Exception e) { }
            });
            receiver.setDaemon(true);
            receiver.start();
            while (sc.hasNextLine()) {
                String msg = sc.nextLine();
                if (msg.equals("exit")) break;
                byte[] buf = msg.getBytes(StandardCharsets.UTF_8);
                if (buf.length > 1024) { System.out.println("Message too long"); continue; }
                s.send(new DatagramPacket(buf, buf.length, ip, remote));
            }
        }
    }
}
