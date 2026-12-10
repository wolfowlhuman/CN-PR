import java.net.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
public class ARQ {
    static final int MODE = 6, N = 5, W = MODE == 5 ? 1 : 3;
    static void send(DatagramSocket s, String msg, InetAddress ip, int port) throws Exception {
        byte[] b = msg.getBytes(StandardCharsets.US_ASCII);
        s.send(new DatagramPacket(b, b.length, ip, port));
    }
    static DatagramPacket receive(DatagramSocket s) throws Exception {
        DatagramPacket p = new DatagramPacket(new byte[32], 32);
        s.receive(p);
        return p;
    }
    static String text(DatagramPacket p) {
        return new String(p.getData(), 0, p.getLength(), StandardCharsets.US_ASCII);
    }
    public static void main(String[] args) throws Exception {
        int port = Integer.getInteger("port", 5000);
        if (args[0].equals("recv")) {
            try (DatagramSocket s = new DatagramSocket(port)) {
                int next = 0;
                boolean dropped = false;
                boolean[] got = new boolean[N];
                s.setSoTimeout(30000);
                while (true) {
                    DatagramPacket p = receive(s);
                    String msg = text(p);
                    if (msg.equals("END")) break;
                    int f = Integer.parseInt(msg.substring(1));
                    if (f < 0 || f >= N) continue;
                    if (f == 1 && !dropped) {
                        dropped = true;
                        System.out.println("Simulated loss of frame 1");
                        continue;
                    }
                    int ack;
                    if (MODE == 7) {
                        if (f >= next + W) continue;
                        got[f] = true;
                        ack = f;
                        while (next < N && got[next]) next++;
                    } else {
                        if (f == next) next++;
                        ack = next - 1;
                    }
                    System.out.println("Frame " + f + ", ACK " + ack);
                    send(s, "A" + ack, p.getAddress(), p.getPort());
                }
            }
        } else {
            InetAddress ip = InetAddress.getByName(args.length > 1 ? args[1] : "localhost");
            try (DatagramSocket s = new DatagramSocket()) {
                s.setSoTimeout(400);
                boolean[] acked = new boolean[N];
                int base = 0;
                for (int tries = 0; base < N && tries < 20; tries++) {
                    int end = Math.min(base + W, N);
                    for (int f = base; f < end; f++) {
                        if (MODE == 7 && acked[f]) continue;
                        System.out.println("Send frame " + f);
                        send(s, "F" + f, ip, port);
                    }
                    try {
                        while (base < end) {
                            int k = Integer.parseInt(text(receive(s)).substring(1));
                            if (k < base || k >= end) continue;
                            if (MODE == 7) {
                                acked[k] = true;
                                while (base < N && acked[base]) base++;
                            } else base = k + 1;
                        }
                    } catch (SocketTimeoutException e) {
                        System.out.println("Timeout; retry outstanding frames");
                    }
                }
                if (base != N) throw new IOException("Transfer failed");
                send(s, "END", ip, port);
                System.out.println("All frames acknowledged");
            }
        }
    }
}
