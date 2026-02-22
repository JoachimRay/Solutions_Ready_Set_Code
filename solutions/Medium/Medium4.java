/*
    MEDIUM 4 – Find Second Largest
    Goal: Given an array, print the second largest element.
    Input:
        n
        a1 a2 ... an
    Output: second largest value (if n<2 behavior: prints 0 or single element)
    Example:
        Input: 5\n5 9 2 4 8\n    Output: 8
*/
import java.util.*;
public class Medium4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextLong();
        }

        if (n == 0) {
            System.out.print(0);
            return;
        }
        if (n == 1) {
            System.out.print(a[0]);
            return;
        }

        Arrays.sort(a);
        System.out.print(a[n - 2]);
    }
}
