# 10 — TCP Hello and file transfer (Java)
## Hello
```bash
javac HelloServer.java HelloClient.java
# Terminal 1
java HelloServer
# Terminal 2
java HelloClient localhost
```
Expect Hello Server on server, Hello Client on client. `println` and `readLine` provide newline framing.
## File transfer
```bash
javac FileServer.java FileClient.java
# Terminal 1
java FileServer received.txt
# Terminal 2
java FileClient localhost sample_input.txt
sha256sum sample_input.txt received.txt
```
`transferTo()` copies bytes until EOF. Closing client socket signals EOF. Wireshark filter `tcp.port == 8080`; Follow TCP Stream. Java `ServerSocket` handles bind/listen; `Socket` connects; `accept()` returns the connected socket.

Run from this folder. Compile with `javac *.java` (JDK 11+). Use the server LAN IP instead of `localhost` on two physical hosts. Wireshark: capture on `lo` for localhost or actual Ethernet/Wi-Fi interface for LAN. If port 8080 is busy, add `-Dport=38080` after `java` on both sides and update the filter.
