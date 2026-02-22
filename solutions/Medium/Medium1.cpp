#include <iostream>
/*
    MEDIUM 1 – Sum of Array Elements
    Goal: Read n and an array of n integers, output their sum.
    Input:
        n
        a1 a2 ... an
    Output: single integer (sum)
    Example:
        Input: 5\n1 2 3 4 5\n    Output: 15
*/
using namespace std;
int main(){
    int n;
    cin >> n;
    long long sum = 0;
    for (int i = 0; i < n; i++) {
        long long x;
        cin >> x;
        sum += x;
    }
    cout << sum;
    return 0;
}
