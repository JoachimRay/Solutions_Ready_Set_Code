/*
    EASY 1 – Sum of Two Numbers
    Goal: Read two integers and output their sum.
    Input: two integers separated by space (e.g. "5 10")
    Output: single integer (e.g. "15")
*/
import java.util.*;
public class Easy1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.print(a + b);
    }
}
