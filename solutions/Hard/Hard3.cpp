#include <iostream>
#include <string>
#include <map>
/*
    HARD 3 – Word Frequency Counter
    Goal: Count occurrences of each word from input and print them in alphabetical order.
    Input: a sequence of words separated by whitespace (EOF-terminated)
    Output: lines of "word: count" sorted by word
    Example:
        Input: apple banana apple mango banana apple
        Output:\napple: 3\nbanana: 2\nmango: 1
*/
using namespace std;
int main(){
    map<string, int> frequency;
    string word;

    while (cin >> word) {
        frequency[word]++;
    }

    for (const auto& entry : frequency) {
        cout << entry.first << ": " << entry.second << "\n";
    }

    return 0;
}
