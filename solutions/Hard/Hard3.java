/*
    HARD 3 – Word Frequency Counter
    Goal: Count occurrences of each word from input and print them in alphabetical order.
    Input: a sequence of words separated by whitespace (EOF-terminated)
    Output: lines of "word: count" sorted by word
    Example:
        Input: apple banana apple mango banana apple
        Output:
        apple: 3
        banana: 2
        mango: 1
*/
import java.util.*;
public class Hard3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        TreeMap<String, Integer> frequency = new TreeMap<>();

        while (scanner.hasNext()) {
            String word = scanner.next();
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
