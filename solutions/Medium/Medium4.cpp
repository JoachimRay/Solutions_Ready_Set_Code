#include <iostream>
#include <vector>
#include <algorithm>
/*
    MEDIUM 4 – Find Second Largest
    Goal: Given an array, print the second largest element.
    Input:
        n
        a1 a2 ... an
    Output: second largest value (if n<2 behavior: prints 0 or single element)
    Example:
        Input: 5\n5 9 2 4 8\n    Output: 8
*/
using namespace std;
int main(){
    int n;
    cin >> n;
    vector<long long> a(n);
    for (int i = 0; i < n; i++) {
        cin >> a[i];
    }

    if (n == 0) {
        cout << 0;
        return 0;
    }
    if (n == 1) {
        cout << a[0];
        return 0;
    }

    sort(a.begin(), a.end(), greater<long long>());
    cout << a[1];
    return 0;
}
