# 17 — Packet header analyzer
Capture authorized wired Ethernet traffic in Wireshark and save as `capture.pcap` (classic pcap). On Kali/Ubuntu:
```bash
sudo apt install libpcap-dev
g++ analyzer.cpp -o analyzer -lpcap
./analyzer capture.pcap
```
`sample_capture.pcap` is a generated small Ethernet test file containing one IPv4/TCP and one IPv4/UDP packet; use `./analyzer sample_capture.pcap` if no real capture available. It is synthetic, not a real Wireshark capture.
Ethernet 14 bytes; IPv4 IHL = (first byte & 15)*4; TCP/UDP begins after IP header; port fields at offsets 0 and 2. Code handles basic untagged Ethernet II/IPv4, not VLAN tags or IPv6, and decodes selected fields. libpcap dependency is required.
