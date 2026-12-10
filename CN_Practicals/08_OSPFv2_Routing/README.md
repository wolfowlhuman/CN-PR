# 08 — OSPFv2 dynamic routing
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
router ospf 1
network 192.168.1.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.3 area 0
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
router ospf 1
network 192.168.2.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.3 area 0
end
```

Verification: `show ip ospf neighbor`, `show ip route`, `show ip ospf interface brief`. Look for O routes (AD 110). OSPF uses cost and IP protocol 89. Wildcard mask = inverse subnet mask.

From PC0 run `ping 192.168.2.2`. Allow routing to converge first.
