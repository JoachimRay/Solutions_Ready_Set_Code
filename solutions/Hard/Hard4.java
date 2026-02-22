/*
    HARD 4 – Temperature Converter
    Goal: Convert between Celsius and Fahrenheit.
    Input: a type character and a numeric value, e.g. "C 100" or "F 212"
    Output: converted temperature labeled accordingly, e.g. "Fahrenheit: 212"
    Notes: Uses standard formulas:
        C -> F: F = C * 9/5 + 32
        F -> C: C = (F - 32) * 5/9
*/
import java.util.*;
public class Hard4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        char type = scanner.next().charAt(0);
        double value = scanner.nextDouble();

        if (type == 'C' || type == 'c') {
            double fahrenheit = value * 9.0 / 5.0 + 32;
            System.out.printf("Fahrenheit: %.2f", fahrenheit);
        } else if (type == 'F' || type == 'f') {
            double celsius = (value - 32) * 5.0 / 9.0;
            System.out.printf("Celsius: %.2f", celsius);
        }
    }
}
