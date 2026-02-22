#include <iostream>
#include <algorithm>
#include <string>
/*
    MEDIUM 3 – Palindrome Checker
    Goal: Check if a string reads the same backward. Print "Palindrome" or "Not".
    Input: single word (e.g. "madam")
    Output: "Palindrome" or "Not"
*/
using namespace std;
int main(){
    string s;
    cin >> s;
    string reversed = s;
    reverse(reversed.begin(), reversed.end());
    cout << (s == reversed ? "Palindrome" : "Not");
    return 0;
}
