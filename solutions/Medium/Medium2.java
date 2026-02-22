/*
    MEDIUM 2 – Count Vowels
    Goal: Count vowels (a, e, i, o, u) in the given string (case-insensitive).
    Input: single word (e.g. "HelloWorld")
    Output: integer count (e.g. "3")
*/
import java.util.*;
public class Medium2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        int count = 0;
        for (char ch : s.toCharArray()) {
            char lower = Character.toLowerCase(ch);
            if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                count++;
            }
        }
        System.out.print(count);
    }
}
