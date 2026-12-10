# Computer Networks — 19 Practical Experiments
Exam-ready C++ algorithms, Java networking (JDK 11+) and Markdown lab instructions, following the supplied CN experiment list. Each numbered folder is independent. Start with its README. All code is deliberately compact; not production networking software.

## Requirements
- g++ with C++11 or newer for algorithm simulations and packet analyzer; JDK 11+ for Java networking (`javac`, `java`).
- Wireshark, Cisco Packet Tracer, Netcat for optional manual demos.
- Experiment 17: `sudo apt install libpcap-dev`.
- Java socket folders: compile with `javac *.java` from within each folder. No external Java dependencies.
- Run socket servers first; use two terminals. For localhost capture on `lo`; for two physical hosts use the actual LAN IP and interface, and permit the lab ports through the firewall. Use authorized lab networks only.

## Index
1. [Line Encoding](01_Line_Encoding/README.md)
2. [Networking Commands and Packet Tracer](02_Networking_Commands_and_Packet_Tracer/README.md)
3. [Hamming Code](03_Hamming_Code/README.md)
4. [CRC](04_CRC/README.md)
5. [One Bit ARQ](05_One_Bit_ARQ/README.md)
6. [Go Back N ARQ](06_Go_Back_N_ARQ/README.md)
7. [Selective Repeat ARQ](07_Selective_Repeat_ARQ/README.md)
8. [OSPFv2 Routing](08_OSPFv2_Routing/README.md)
9. [RIP Routing](09_RIP_Routing/README.md)
10. [TCP Hello and File Transfer](10_TCP_Hello_and_File_Transfer/README.md)
11. [TCP Calculator](11_TCP_Calculator/README.md)
12. [TCP Audio and Video Transfer](12_TCP_Audio_and_Video_Transfer/README.md)
13. [UDP File Transfer](13_UDP_File_Transfer/README.md)
14. [Wireshark Packet Analysis](14_Wireshark_Packet_Analysis/README.md)
15. [Subnetting](15_Subnetting/README.md)
16. [DNS Lookup](16_DNS_Lookup/README.md)
17. [Packet Header Analyzer](17_Packet_Header_Analyzer/README.md)
18. [TCP Multithreaded Chat](18_TCP_Multithreaded_Chat/README.md)
19. [UDP Multithreaded Chat](19_UDP_Multithreaded_Chat/README.md)

## Quick revision
- Java TCP server: ServerSocket → accept → input/output streams → close. Client: Socket → input/output streams → close.
- Java UDP: DatagramSocket → DatagramPacket → receive/send → close.
- Hamming: parity positions 1,2,4,8; syndrome locates one flipped bit.
- CRC: append zeros → XOR divide → append remainder → receiver divide.
- Stop-and-Wait: resend one; GBN: resend outstanding; SR: resend only missing.
- OSPF: cost, Dijkstra, AD 110. RIP: hops, Bellman-Ford, AD 120.
- Ethernet II 14 B; IPv4/TCP minimum 20 B; UDP 8 B.

## Scope
For ARQ the short programs are manual simulations; optional Java UDP demonstrations are supplied for captures. CRC correction is optional and assumes one bit flipped. UDP file transfer is intentionally unreliable and requires hash verification. The calculator combines arithmetic and trig. Audio/video samples are not bundled; use your own files. Non-coding practicals 02, 08, 09, 14, 15 use Markdown instructions (not Packet Tracer project files). The source list does not mandate exact topology, so examples use simple networks. Packet analyzer sample PCAP is synthetic.

## Java conversion
Experiments 10–13, 16, 18–19 and optional socket demos in 05–07 are Java. Remaining C++ simulations, packet analyzer and Markdown-only practicals are unchanged. Java uses high-level wrappers around sockets rather than raw C Berkeley calls. Confirm Java is accepted if the examiner mandates native Berkeley primitives.

## Validation
All 18 Java source files compiled. Localhost smoke tests passed for Hello, calculator (addition, sine, division by zero), TCP file transfers in 10 and 12, UDP file transfer (byte-for-byte comparison), all three optional ARQ demos, localhost DNS, TCP chat and UDP chat. Tests used available alternate ports. External DNS, physical network transfers, Packet Tracer, and Wireshark GUI were not tested in this update. Non-Java files were retained unchanged except instructions for the optional Java ARQ demos. Experiment 17 needs libpcap-dev; the previous build did not compile it because the library was unavailable.
