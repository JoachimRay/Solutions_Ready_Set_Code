#include <iostream>
#include <string>
#include <cctype>
/*
    MEDIUM 2 – Count Vowels
    Goal: Count vowels (a, e, i, o, u) in the given string (case-insensitive).
    Input: single word (e.g. "HelloWorld")
    Output: integer count (e.g. "3")
*/
using namespace std;
int main(){
    string s;
    cin >> s;
    int count = 0;
    for (char ch : s) {
        char lower = tolower(static_cast<unsigned char>(ch));
        if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
            count++;
        }
    }
    cout << count;
    return 0;
}
