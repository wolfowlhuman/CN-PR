# 13 — UDP file transfer (Java)
`javac *.java`. Terminal 1: `java UDPServer received.txt`. Terminal 2: `java UDPClient localhost sample_input.txt`.
For script, audio and video, restart both with matching input/output names (sample_script.sh, audio.mp3, video.mp4). Supply own media. Compare SHA-256 hashes. `DatagramSocket` sends/receives `DatagramPacket`; zero-length datagram marks EOF. Timeout after 30 seconds of inactivity. UDP does not guarantee delivery/order; file may be corrupted or incomplete. Small files and controlled lab only. Wireshark: `udp.port == 8080`.

Run from this folder. Compile with `javac *.java` (JDK 11+). Use the server LAN IP instead of `localhost` on two physical hosts. Wireshark: capture on `lo` for localhost or actual Ethernet/Wi-Fi interface for LAN. If port 8080 is busy, add `-Dport=38080` after `java` on both sides and update the filter.
