# 01 — Line encoding
Aim: Implement Unipolar NRZ, Polar NRZ-L, NRZ-I, Bipolar AMI, Manchester and Differential Manchester.

```bash
g++ encoding.cpp -o encoding && ./encoding
```
Input: `10110`. Output: symbolic levels, not graphical waveforms. Manchester uses IEEE 802.3 convention (1 = LH, 0 = HL); differential Manchester uses a starting transition for 0 and a mandatory middle transition. Initial levels are chosen in code. NRZ-I flips for 1; AMI alternates the polarity of successive 1s.
