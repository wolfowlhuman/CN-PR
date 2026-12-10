#include <iostream>
#include <string>
using namespace std;
string divide(string d, string g) {
    int n=d.size(), m=g.size();
    for(int i=0;i<=n-m;i++)
        if(d[i]=='1') for(int j=0;j<m;j++)
            d[i+j]=(d[i+j]==g[j])?'0':'1';
    return d.substr(n-m+1);
}
int main() {
    string d,g,received;
    cout << "Enter data and generator: "; cin >> d >> g;
    if(d.empty() || g.size()<2 || g.front()!='1' || g.back()!='1' ||
       d.find_first_not_of("01")!=string::npos || g.find_first_not_of("01")!=string::npos) return 1;
    string crc=divide(d+string(g.size()-1,'0'),g);
    cout << "CRC: " << crc << "\nCodeword: " << d+crc;
    cout << "\nEnter received data: "; cin >> received;
    if(received.size()!=d.size()+crc.size() || received.find_first_not_of("01")!=string::npos) return 1;
    if(divide(received,g).find('1')==string::npos) cout << "No error detected\n";
    else {
        cout << "Error detected\n";
        string corrected; int matches=0;
        for(size_t i=0;i<received.size();i++) {
            string t=received; t[i]=(t[i]=='0')?'1':'0';
            if(divide(t,g).find('1')==string::npos) { corrected=t; matches++; }
        }
        if(matches==1) cout << "Possible single-bit correction: " << corrected << '\n';
        else cout << "Cannot uniquely correct error\n";
    }
}
