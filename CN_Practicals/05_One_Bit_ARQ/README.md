# 05 — One Bit ARQ
```bash
g++ one_bit_arq.cpp -o one_bit_arq && ./one_bit_arq
```
Send one frame, wait for ACK, alternate sequence 0/1.
Sample input: 3 frames; ACK 1, 0, 1, 1.

The short program is a manual ACK simulation (no real sockets, timers or receiver state). For a network demonstration use `nc -u -l 5000` on the receiver and `nc -u RECEIVER_IP 5000` on the sender. Manually exchange numbered frames and ACKs as above, withholding an ACK to demonstrate retransmission. Wireshark filter: `udp.port == 5000`.

Optional: `ARQ.java` implements a small two-peer UDP demo with a real timeout and a deliberately dropped frame. See `NETWORK_DEMO.md`.
