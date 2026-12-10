# 09 — RIPv2 dynamic routing
Topology: PC0 — R1 — R2 — PC1. Use two 1941 routers and automatic cable selection. G0/0 connects to each PC; G0/1 connects routers. PC0: 192.168.1.2/24 gateway 192.168.1.1. PC1: 192.168.2.2/24 gateway 192.168.2.1. Inter-router link: 10.0.0.0/30.

### R1
```text
enable
configure terminal
interface g0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit
interface g0/1
ip address 10.0.0.1 255.255.255.252
no shutdown
exit
router rip
version 2
network 192.168.1.0
network 10.0.0.0
no auto-summary
end
```

### R2
```text
enable
configure terminal
interface g0/0
ip address 192.168.2.1 255.255.255.0
no shutdown
exit
interface g0/1
ip address 10.0.0.2 255.255.255.252
no shutdown
exit
router rip
version 2
network 192.168.2.0
network 10.0.0.0
no auto-summary
end
```

If reusing OSPF topology, remove OSPF with `no router ospf 1` on both routers. Verification: `show ip route`, `show ip protocols`, `show ip rip database`. Look for R routes (AD 120). RIPv2 uses hop count, max 15, UDP 520.

From PC0 run `ping 192.168.2.2`. Allow routing to converge first.
