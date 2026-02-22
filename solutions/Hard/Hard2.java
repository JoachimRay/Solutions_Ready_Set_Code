/*
    HARD 2 – Simple Bank Account Simulator
    Goal: Process commands to deposit, withdraw, and show balance.
    Commands:
        DEPOSIT x   (add x)
        WITHDRAW x  (subtract x)
        BALANCE      (print current balance)
    Example:
        DEPOSIT 100\nWITHDRAW 40\nBALANCE  --> Balance: 60
*/
import java.util.*;
public class Hard2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        long balance = 0;

        while (scanner.hasNext()) {
            String command = scanner.next();
            if (command.equals("DEPOSIT")) {
                long amount = scanner.nextLong();
                balance += amount;
            } else if (command.equals("WITHDRAW")) {
                long amount = scanner.nextLong();
                balance -= amount;
            } else if (command.equals("BALANCE")) {
                System.out.println("Balance: " + balance);
            }
        }
    }
}
