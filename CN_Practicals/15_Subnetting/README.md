# 15 — Subnetting in Packet Tracer
Divide 192.168.1.0/24 into 4 equal subnets: borrow 2 bits → /26, mask 255.255.255.192, block size 64, 62 usable hosts each.

| Network | Usable (last octet) | Broadcast (last octet) |
|---|---|---|
| 192.168.1.0/26 | 1–62 | 63 |
| 192.168.1.64/26 | 65–126 | 127 |
| 192.168.1.128/26 | 129–190 | 191 |
| 192.168.1.192/26 | 193–254 | 255 |

Topology: two PCs → switch 1 → router G0/0; two PCs → switch 2 → router G0/1. Demonstrate first two subnets. All PCs use /26.

| PC | IP | Gateway |
|---|---|---|
| PC0 | 192.168.1.2 | 192.168.1.1 |
| PC1 | 192.168.1.3 | 192.168.1.1 |
| PC2 | 192.168.1.66 | 192.168.1.65 |
| PC3 | 192.168.1.67 | 192.168.1.65 |

```text
enable
configure terminal
interface g0/0
ip address 192.168.1.1 255.255.255.192
no shutdown
exit
interface g0/1
ip address 192.168.1.65 255.255.255.192
no shutdown
end
show ip route
```
Ping PC1 and PC2 from PC0. Directly connected networks need no dynamic routing. Subnets = 2^borrowed bits; conventional usable hosts = 2^host bits - 2; block size = 256 - relevant mask octet. This example calculates four subnets and implements two; add interfaces or VLANs if all four must be configured.
