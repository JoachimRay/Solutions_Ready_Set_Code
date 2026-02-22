#include <iostream>
#include <algorithm>
#include <string>
/*
    EASY 5 – Reverse a String
    Goal: Reverse the input string and print it.
    Input: single word (e.g. "hello")
    Output: reversed string (e.g. "olleh")
*/
using namespace std;
int main(){
    string s;
    cin >> s;
    reverse(s.begin(), s.end());
    cout << s;
    return 0;
}
