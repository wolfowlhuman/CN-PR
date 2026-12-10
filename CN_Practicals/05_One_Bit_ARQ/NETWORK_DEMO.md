# Optional UDP network demonstration (Java)
`javac ARQ.java`.
Terminal 1: `java ARQ recv`. Terminal 2: `java ARQ send localhost` (or receiver LAN IP).
Wireshark filter `udp.port == 5000`. Five frames; window 1. Receiver deliberately ignores frame 1 once; sender uses a 400 ms receive timeout. Receiver times out after 30 seconds without traffic.
Fixed-size lab demo using absolute frame IDs for readability, not a complete protocol (no wraparound, no individual frame timers, END is unacknowledged). Use the main C++ simulation for the short exam version. For an alternate port run both with `java -Dport=15000 ARQ ...`.
