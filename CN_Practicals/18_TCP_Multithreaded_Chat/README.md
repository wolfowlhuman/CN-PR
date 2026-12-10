# 18 — TCP multithreaded chat (Java)
`javac *.java`. Terminal 1: `java Server`. Terminal 2: `java Client localhost`. Type messages on either side; type `exit` to close each local program. `Chat.java` is shared: main thread sends with PrintWriter; daemon thread receives with BufferedReader. Newline framing preserves message boundaries; one-to-one plaintext chat, not a multi-client room. When peer disconnects, type exit locally. Wireshark: `tcp.port == 8080`, Follow TCP Stream.

Run from this folder. Compile with `javac *.java` (JDK 11+). Use the server LAN IP instead of `localhost` on two physical hosts. Wireshark: capture on `lo` for localhost or actual Ethernet/Wi-Fi interface for LAN. If port 8080 is busy, add `-Dport=38080` after `java` on both sides and update the filter.
