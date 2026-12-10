# 06 — Go Back N ARQ
```bash
g++ go_back_n.cpp -o go_back_n && ./go_back_n
```
Send a window; cumulative ACK advances the base. Retransmit outstanding frames starting at the missing frame. Receiver discards out-of-order frames.
Sample input: 5 frames, window 3; ACK 0, 3, 4. Use -1 for no ACK in the first window.

The short program is a manual ACK simulation (no real sockets, timers or receiver state). For a network demonstration use `nc -u -l 5000` on the receiver and `nc -u RECEIVER_IP 5000` on the sender. Manually exchange numbered frames and ACKs as above, withholding an ACK to demonstrate retransmission. Wireshark filter: `udp.port == 5000`.

Optional: `ARQ.java` implements a small two-peer UDP demo with a real timeout and a deliberately dropped frame. See `NETWORK_DEMO.md`.
