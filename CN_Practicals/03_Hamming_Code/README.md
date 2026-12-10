# 03 — Hamming Code
```bash
g++ hamming.cpp -o hamming && ./hamming
```
Enter 7 or 8 bits (ASCII A = `01000001`), then a bit position to flip (e.g. 6). 0 means no error. Parity positions 1, 2, 4, 8; even parity; XOR indices of set bits gives the single-bit error position. Standard Hamming code cannot reliably correct multiple errors.

## Peer-to-peer capture (separate manual demo)
Receiver: `nc -u -l 5000`. Sender: `nc -u RECEIVER_IP 5000` (replace with actual lab IP). Type the generated codeword, then a corrupted version. Capture on the lab interface with Wireshark display filter `udp.port == 5000`. This transmits the codeword as text, not a link-layer Hamming implementation. Netcat syntax may differ by version.
