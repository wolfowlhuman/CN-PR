#include <iostream>
using namespace std;
int main() {
    int n,seq=0,ack;
    cout << "Enter number of frames: "; cin >> n;
    for(int i=1;i<=n;) {
        cout << "Sending Frame " << i << " [Sequence: " << seq << "]\n";
        cout << "ACK received? (1/0): "; if(!(cin>>ack)) return 1;
        if(ack==1) { cout << "Acknowledged\n"; seq=1-seq; i++; }
        else cout << "Timeout! Retransmitting...\n";
    }
    cout << "All frames transmitted\n";
}
