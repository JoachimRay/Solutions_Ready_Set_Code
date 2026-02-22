/*
    MEDIUM 1 – Sum of Array Elements
    Goal: Read n and an array of n integers, output their sum.
    Input:
        n
        a1 a2 ... an
    Output: single integer (sum)
    Example:
        Input: 5\n1 2 3 4 5\n    Output: 15
*/
import java.util.*;
public class Medium1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += scanner.nextLong();
        }
        System.out.print(sum);
    }
}
