#include <iostream>
#include <algorithm>
using namespace std;
int main() {
    int n,w,ack;
    cout << "Enter total frames and window size: "; cin >> n >> w;
    if(n<1 || w<1) return 1;
    for(int i=0;i<n;) {
        int end=min(i+w,n);
        for(int j=i;j<end;j++) cout << "Sending Frame " << j << '\n';
        cout << "Enter last acknowledged frame: "; if(!(cin>>ack)) return 1;
        if(ack>=i-1 && ack<end) {
            i=ack+1;
            if(i<end) cout << "Timeout! Retransmitting...\n";
        } else cout << "Invalid ACK\n";
    }
    cout << "All frames transmitted\n";
}
