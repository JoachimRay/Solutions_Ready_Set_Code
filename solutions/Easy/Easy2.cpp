#include <iostream>
/*
    EASY 2 – Even or Odd
    Goal: Check if a number is even or odd and print "Even" or "Odd".
    Input: single integer (e.g. "9")
    Output: "Even" or "Odd" (e.g. "Odd")
*/
using namespace std;
int main() {
    int n;
    cin >> n;
    cout << (n % 2 == 0 ? "Even" : "Odd");
    return 0;
}
