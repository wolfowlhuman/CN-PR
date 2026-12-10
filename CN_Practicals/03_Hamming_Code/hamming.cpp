#include <iostream>
#include <string>
using namespace std;
int main() {
    string data; cout << "Enter 7 or 8 bits: "; cin >> data;
    if ((data.size()!=7 && data.size()!=8) || data.find_first_not_of("01")!=string::npos) return 1;
    int h[13]={0}, n=data.size()+4, j=0, error=0, pos;
    for(int i=1;i<=n;i++)
        if(i!=1 && i!=2 && i!=4 && i!=8) h[i]=data[j++]-'0';
    for(int p=1;p<=n;p*=2)
        for(int i=1;i<=n;i++) if(i&p) h[p]^=h[i];
    cout << "Hamming Code: ";
    for(int i=1;i<=n;i++) cout << h[i];
    cout << "\nEnter error position (0 for none): "; cin >> pos;
    if(pos>=1 && pos<=n) h[pos]^=1;
    cout << "Received: "; for(int i=1;i<=n;i++) cout << h[i];
    for(int i=1;i<=n;i++) if(h[i]) error^=i;
    cout << "\nError position: " << error;
    if(error>0 && error<=n) h[error]^=1;
    cout << "\nCorrected Code: "; for(int i=1;i<=n;i++) cout << h[i];
    cout << '\n';
}
