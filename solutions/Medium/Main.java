/*
    MEDIUM 5 – Simple Calculator
    Goal: Perform + - * / between two numbers and print the result.
    Input: two numbers and an operator (e.g. "10 5 *")
    Output: result (e.g. "50")
    Note: division by zero returns 0 in this simple implementation.
*/
import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        char op = scanner.next().charAt(0);

        double result = 0;
        if (op == '+') result = a + b;
        else if (op == '-') result = a - b;
        else if (op == '*') result = a * b;
        else if (op == '/') result = (b == 0 ? 0 : a / b);

        System.out.print(result);
    }
}
