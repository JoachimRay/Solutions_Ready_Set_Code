/*
    HARD 1 – Student Grade Analyzer
    Goal: Read number of students and their grades; print average, highest, lowest.
    Input:
        n
        g1 g2 ... gn
    Output:
        Average: <avg>
        Highest: <high>
        Lowest: <low>
    Example:
        Input: 5\n87 90 78 92 88\n
*/
import java.util.*;
public class Hard1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.out.print("Average: 0\nHighest: 0\nLowest: 0");
            return;
        }

        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.print("Average: 0\nHighest: 0\nLowest: 0");
            return;
        }

        double sum = 0;
        double highest = Double.NEGATIVE_INFINITY;
        double lowest = Double.POSITIVE_INFINITY;

        for (int i = 0; i < n; i++) {
            double grade = scanner.nextDouble();
            sum += grade;
            highest = Math.max(highest, grade);
            lowest = Math.min(lowest, grade);
        }

        System.out.printf("Average: %.2f%n", sum / n);
        System.out.printf("Highest: %.2f%n", highest);
        System.out.printf("Lowest: %.2f", lowest);
    }
}
