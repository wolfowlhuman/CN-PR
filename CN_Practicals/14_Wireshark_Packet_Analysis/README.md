# 14 — Wireshark packet analysis (no code)
1. Open Wireshark and capture on wired Ethernet or Wi-Fi interface (lo for local socket programs).
2. Generate authorized lab traffic: `ping -c 4 RECEIVER_IP`, run TCP/UDP socket examples, `nslookup example.com` if DNS available.
3. Stop capture and expand each relevant protocol in Packet Details.

| Header | Size | Important fields | Display filter |
|---|---|---|---|
| Ethernet II | 14 B | Source/destination MAC, EtherType | `eth` |
| IPv4 | 20–60 B | Version, IHL, length, TTL, protocol, source/destination IP, checksum | `ip` |
| TCP | 20–60 B | Ports, sequence/ACK, flags, window, checksum | `tcp` |
| UDP | 8 B | Ports, length, checksum | `udp` |

EtherType IPv4 0x0800, ARP 0x0806, IPv6 0x86DD. IP protocol ICMP 1, TCP 6, UDP 17, OSPF 89. TCP handshake SYN → SYN-ACK → ACK; filter `tcp.flags.syn == 1`; right-click Follow TCP Stream. `tcp.analysis.retransmission`, `dns`, `arp`, `icmp` are useful display filters. Ethernet FCS is CRC-32 (4 B), frequently stripped by NIC. Ethernet MTU 1500 B; min frame 64 B including FCS. Wireless captures may expose Ethernet-style or raw 802.11 headers depending on adapter/mode. Capture only authorized traffic.
