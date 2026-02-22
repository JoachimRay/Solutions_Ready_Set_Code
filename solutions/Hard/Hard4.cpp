#include <iostream>
#include <iomanip>
/*
    HARD 4 – Temperature Converter
    Goal: Convert between Celsius and Fahrenheit.
    Input: a type character and a numeric value, e.g. "C 100" or "F 212"
    Output: converted temperature labeled accordingly, e.g. "Fahrenheit: 212"
    Notes: Uses standard formulas:
        C -> F: F = C * 9/5 + 32
        F -> C: C = (F - 32) * 5/9
*/
using namespace std;
int main(){
    char type;
    double value;
    cin >> type >> value;

    cout << fixed << setprecision(2);
    if (type == 'C' || type == 'c') {
        double fahrenheit = value * 9.0 / 5.0 + 32;
        cout << "Fahrenheit: " << fahrenheit;
    } else if (type == 'F' || type == 'f') {
        double celsius = (value - 32) * 5.0 / 9.0;
        cout << "Celsius: " << celsius;
    }

    return 0;
}
