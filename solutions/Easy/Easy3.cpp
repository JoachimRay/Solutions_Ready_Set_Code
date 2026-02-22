#include <iostream>
/*
    EASY 3 – Factorial Calculator
    Goal: Compute factorial of n (n <= 10).
    Input: single integer n (e.g. "5")
    Output: factorial value (e.g. "120")
*/
using namespace std;
int main() {
    int n;
    cin >> n;
    long long factorial = 1;
    for (int i = 2; i <= n; i++) {
        factorial *= i;
    }
    cout << factorial;
    return 0;
}
