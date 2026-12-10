#include <iostream>
#include <cstdio>
#include <pcap.h>
using namespace std;
int main(int argc,char** argv) {
    char err[PCAP_ERRBUF_SIZE];
    pcap_t *h=pcap_open_offline(argc>1?argv[1]:"capture.pcap",err);
    if(!h) { cerr << err << '\n'; return 1; }
    if(pcap_datalink(h)!=DLT_EN10MB) { cerr << "Ethernet capture required\n"; pcap_close(h); return 1; }
    pcap_pkthdr *hdr; const u_char *p;
    while(pcap_next_ex(h,&hdr,&p)==1) {
        if(hdr->caplen<14) continue;
        cout << "\nEthernet Frame\n";
        printf("Source MAC: "); for(int i=6;i<12;i++) printf("%02x%s",(unsigned)p[i],i==11?"\n":":");
        printf("Destination MAC: "); for(int i=0;i<6;i++) printf("%02x%s",(unsigned)p[i],i==5?"\n":":");
        printf("EtherType: 0x%04x\n",(unsigned)(p[12]*256+p[13]));
        if(p[12]!=8 || p[13]!=0 || hdr->caplen<34) continue;
        const u_char *ip=p+14; int len=(ip[0]&15)*4;
        if((ip[0]>>4)!=4 || len<20 || hdr->caplen<14u+(unsigned)len) continue;
        printf("Source IP: %u.%u.%u.%u\n",(unsigned)ip[12],(unsigned)ip[13],(unsigned)ip[14],(unsigned)ip[15]);
        printf("Destination IP: %u.%u.%u.%u\n",(unsigned)ip[16],(unsigned)ip[17],(unsigned)ip[18],(unsigned)ip[19]);
        cout << "TTL: " << (int)ip[8] << " Protocol: " << (int)ip[9] << '\n';
        if(((ip[6]&31)<<8)|ip[7]) continue; // non-initial fragment
        int need=ip[9]==6?20:ip[9]==17?8:0;
        if(!need || hdr->caplen<14u+(unsigned)(len+need) || ip[2]*256+ip[3]<len+need) continue;
        const u_char *t=ip+len;
        cout << (ip[9]==6?"TCP":"UDP") << '\n';
        cout << "Source Port: " << t[0]*256+t[1] << '\n';
        cout << "Destination Port: " << t[2]*256+t[3] << '\n';
        if(ip[9]==6) cout << "TCP flags: " << (int)t[13] << '\n';
        else cout << "UDP length: " << t[4]*256+t[5] << '\n';
    }
    pcap_close(h);
}
