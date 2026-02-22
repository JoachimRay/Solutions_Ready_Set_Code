/*
    EASY 4 – Find Maximum
    Goal: Read three integers and print the largest.
    Input: three integers separated by spaces (e.g. "4 9 2")
    Output: the largest integer (e.g. "9")
*/
import java.util.*;
public class Easy4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        System.out.print(Math.max(a, Math.max(b, c)));
    }
}
