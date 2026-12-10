# 04 — CRC
```bash
g++ crc.cpp -o crc && ./crc
```
Input: `1101011011 10011`. Codeword: `11010110111110`. Enter that codeword for no detected error, or `11010110111111` for an error.
CRC = XOR division of data padded with generator-length-minus-one zeros. The receiver divides the received word again. CRC normally detects rather than corrects errors. `crc_optional_correction.cpp` tries all single-bit flips if correction is explicitly required; it assumes a single-bit error and a unique candidate. Compile it separately.

Wireshark: receiver `nc -u -l 5000`; sender `nc -u RECEIVER_IP 5000`. Send generated codeword as text, filter `udp.port == 5000`. This is a separate demonstration, not actual Ethernet FCS.
