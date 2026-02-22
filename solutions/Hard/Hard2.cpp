#include <iostream>
#include <string>
/*
    HARD 2 – Simple Bank Account Simulator
    Goal: Process commands to deposit, withdraw, and show balance.
    Commands:
        DEPOSIT x   (add x)
        WITHDRAW x  (subtract x)
        BALANCE      (print current balance)
    Example:
        DEPOSIT 100\nWITHDRAW 40\nBALANCE  --> Balance: 60
*/
using namespace std;
int main(){
    long long balance = 0;
    string command;

    while (cin >> command) {
        if (command == "DEPOSIT") {
            long long amount;
            cin >> amount;
            balance += amount;
        } else if (command == "WITHDRAW") {
            long long amount;
            cin >> amount;
            balance -= amount;
        } else if (command == "BALANCE") {
            cout << "Balance: " << balance << "\n";
        }
    }

    return 0;
}
