#include <iostream>
#include <string>
using namespace std;
int main() {
    string bits; cout << "Enter binary data: "; cin >> bits;
    if (bits.find_first_not_of("01") != string::npos) return 1;
    cout << "Unipolar NRZ: ";
    for (char b : bits) cout << (b=='1' ? "+" : "0") << ' ';
    cout << "\nPolar NRZ-L: ";
    for (char b : bits) cout << (b=='1' ? "+" : "-") << ' ';
    cout << "\nNRZ-I: "; int level=-1;
    for (char b : bits) {
        if (b=='1') level=-level;
        cout << (level==1 ? "+" : "-") << ' ';
    }
    cout << "\nBipolar AMI: "; level=-1;
    for (char b : bits) {
        if (b=='1') { level=-level; cout << (level==1 ? "+" : "-"); }
        else cout << '0';
        cout << ' ';
    }
    cout << "\nManchester: ";
    for (char b : bits) cout << (b=='1' ? "LH" : "HL") << ' ';
    cout << "\nDifferential Manchester: "; level=1;
    for (char b : bits) {
        if (b=='0') level=-level;
        cout << (level==1 ? "HL" : "LH") << ' ';
        level=-level;
    }
    cout << '\n';
}
