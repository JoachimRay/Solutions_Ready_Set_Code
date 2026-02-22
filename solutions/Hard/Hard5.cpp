#include <iostream>
#include <string>
#include <unordered_map>
/*
    HARD 5 – Mini Shopping Cart
    Goal: Simulate a simple shopping cart with ADD, REMOVE, and TOTAL commands.
    Commands:
        ADD <item> <price>
        REMOVE <item>
        TOTAL  (prints total price of items in cart)
    Example:
        ADD apple 50\nADD banana 20\nREMOVE apple\nTOTAL  -> Total: 20
*/
using namespace std;
int main(){
    unordered_map<string, long long> cart;
    string command;

    while (cin >> command) {
        if (command == "ADD") {
            string item;
            long long price;
            cin >> item >> price;
            cart[item] = price;
        } else if (command == "REMOVE") {
            string item;
            cin >> item;
            cart.erase(item);
        } else if (command == "TOTAL") {
            long long total = 0;
            for (const auto& entry : cart) {
                total += entry.second;
            }
            cout << "Total: " << total << "\n";
        }
    }

    return 0;
}
