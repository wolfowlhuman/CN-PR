# 02 — Networking commands and Packet Tracer
## Wired and wireless LAN
Add one 2960 switch and four PCs. Connect each PC to the switch using copper straight-through. Set IPs 192.168.1.1–192.168.1.4, mask 255.255.255.0. Ping another PC. For physical lab use known-good Ethernet cables (or terminate both ends with T568B: white-orange, orange, white-green, blue, white-blue, green, white-brown, brown); test cable and enable NICs. For wireless, use an AP and wireless-capable PCs, configure a common SSID/security and assign addresses in one subnet.

| Command | Purpose |
|---|---|
| `ping 192.168.1.2` | Connectivity |
| `ipconfig /all` / `ip addr` / `ifconfig` | Interface config |
| `arp -a` / `ip neigh` | ARP cache |
| `netstat -an` / `ss -tuln` | Connections/listeners |
| `nbtstat -n` (Windows) | NetBIOS names |
| `nslookup example.com` | DNS |
| `route print` / `ip route` | Routing table |
| `tracert example.com` / `traceroute example.com` | Path |
| `pathping example.com` (Windows) | Path and loss |
| `nmap 192.168.1.2` | Scan authorized lab host |

## Switch port assignment
```text
enable
configure terminal
hostname SW1
interface fa0/1
switchport mode access
switchport access vlan 1
no shutdown
end
show vlan brief
show mac address-table
```
## Router (two LANs)
Connect PCs to G0/0 and G0/1 of a 1941 router (directly or through switches). PC0: 192.168.1.2/24 gateway 192.168.1.1; PC1: 192.168.2.2/24 gateway 192.168.2.1.
```text
enable
configure terminal
interface g0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit
interface g0/1
ip address 192.168.2.1 255.255.255.0
no shutdown
end
show ip interface brief
show ip route
```
Ping PC1 from PC0. Interface names depend on router model. No dynamic routing is needed for directly connected networks.
