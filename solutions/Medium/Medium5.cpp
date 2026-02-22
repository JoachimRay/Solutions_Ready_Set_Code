#include <iostream>
/*
    MEDIUM 5 – Simple Calculator
    Goal: Perform + - * / between two numbers and print the result.
    Input: two numbers and an operator (e.g. "10 5 *")
    Output: result (e.g. "50")
    Note: division by zero returns 0 in this simple implementation.
*/
using namespace std;
int main(){
    double a, b;
    char op;
    cin >> a >> b >> op;

    double result = 0;
    if (op == '+') result = a + b;
    else if (op == '-') result = a - b;
    else if (op == '*') result = a * b;
    else if (op == '/') result = (b == 0 ? 0 : a / b);

    cout << result;
    return 0;
}
