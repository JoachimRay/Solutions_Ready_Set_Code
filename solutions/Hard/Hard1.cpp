#include <iostream>
#include <vector>
#include <algorithm>
#include <iomanip>
/*
    HARD 1 – Student Grade Analyzer
    Goal: Read number of students and their grades; print average, highest, lowest.
    Input:
        n
        g1 g2 ... gn
    Output:
        Average: <avg>\nHighest: <high>\nLowest: <low>
    Example:
        Input: 5\n87 90 78 92 88\n
*/
using namespace std;
int main(){
    int n;
    if (!(cin >> n) || n <= 0) {
        cout << "Average: 0\nHighest: 0\nLowest: 0";
        return 0;
    }

    vector<double> grades(n);
    double sum = 0;
    for (int i = 0; i < n; i++) {
        cin >> grades[i];
        sum += grades[i];
    }

    double highest = *max_element(grades.begin(), grades.end());
    double lowest = *min_element(grades.begin(), grades.end());

    cout << fixed << setprecision(2);
    cout << "Average: " << (sum / n) << "\n";
    cout << "Highest: " << highest << "\n";
    cout << "Lowest: " << lowest;
    return 0;
}
