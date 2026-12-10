import java.net.*;
import java.util.*;
public class DNSLookup {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hostname or IP: ");
        String input = sc.nextLine();
        InetAddress ip = InetAddress.getByName(input);
        System.out.println("IP: " + ip.getHostAddress());
        System.out.println("Hostname: " + ip.getCanonicalHostName());
    }
}
