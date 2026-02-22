/*
    MEDIUM 3 – Palindrome Checker
    Goal: Check if a string reads the same backward. Print "Palindrome" or "Not".
    Input: single word (e.g. "madam")
    Output: "Palindrome" or "Not"
*/
import java.util.*;
public class Medium3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        String reversed = new StringBuilder(s).reverse().toString();
        System.out.print(s.equals(reversed) ? "Palindrome" : "Not");
    }
}
