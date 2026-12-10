#include <iostream>
#include <algorithm>
using namespace std;
int main() {
    int n,w,ack;
    cout << "Enter total frames and window size: "; cin >> n >> w;
    if(n<1 || w<1) return 1;
    for(int i=0;i<n;i+=w) {
        int end=min(i+w,n);
        for(int j=i;j<end;j++) cout << "Sending Frame " << j << '\n';
        for(int j=i;j<end;j++) {
            cout << "ACK for Frame " << j << " (1/0): "; if(!(cin>>ack)) return 1;
            while(ack!=1) {
                cout << "Retransmitting Frame " << j << "\nACK received? (1/0): ";
                if(!(cin>>ack)) return 1;
            }
        }
    }
    cout << "All frames transmitted\n";
}
