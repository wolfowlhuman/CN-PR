# 07 — Selective Repeat ARQ
```bash
g++ selective_repeat.cpp -o selective_repeat && ./selective_repeat
```
Send a window; individual ACKs; retransmit only missing frames. Real receivers buffer out-of-order frames.
Sample input: 4 frames, window 4; ACK 1, 0, 1, 1, 1.

The short program is a manual ACK simulation (no real sockets, timers or receiver state). For a network demonstration use `nc -u -l 5000` on the receiver and `nc -u RECEIVER_IP 5000` on the sender. Manually exchange numbered frames and ACKs as above, withholding an ACK to demonstrate retransmission. Wireshark filter: `udp.port == 5000`.

Optional: `ARQ.java` implements a small two-peer UDP demo with a real timeout and a deliberately dropped frame. See `NETWORK_DEMO.md`.
