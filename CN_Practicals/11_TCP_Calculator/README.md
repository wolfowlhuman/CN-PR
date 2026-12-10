# 11 — TCP calculator (Java)
Arithmetic and trigonometry in one pair. Run `javac *.java`, then `java CalculatorServer` and `java CalculatorClient localhost` in separate terminals. Restart server each request. Inputs: `10 + 20`, `20 / 5`, `30 sin`, `60 cos`, `45 tan` (or s/c/t). Angles are in degrees. Scanner parses operands; Math handles trig; PrintWriter returns result. Assumes valid token input. Wireshark: `tcp.port == 8080`, Follow TCP Stream.

Run from this folder. Compile with `javac *.java` (JDK 11+). Use the server LAN IP instead of `localhost` on two physical hosts. Wireshark: capture on `lo` for localhost or actual Ethernet/Wi-Fi interface for LAN. If port 8080 is busy, add `-Dport=38080` after `java` on both sides and update the filter.
