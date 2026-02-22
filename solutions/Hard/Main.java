/*
    HARD 5 – Mini Shopping Cart
    Goal: Simulate a simple shopping cart with ADD, REMOVE, and TOTAL commands.
    Commands:
        ADD <item> <price>
        REMOVE <item>
        TOTAL  (prints total price of items in cart)
    Example:
        ADD apple 50\nADD banana 20\nREMOVE apple\nTOTAL  -> Total: 20
*/
import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Long> cart = new HashMap<>();

        while (scanner.hasNext()) {
            String command = scanner.next();
            if (command.equals("ADD")) {
                String item = scanner.next();
                long price = scanner.nextLong();
                cart.put(item, price);
            } else if (command.equals("REMOVE")) {
                String item = scanner.next();
                cart.remove(item);
            } else if (command.equals("TOTAL")) {
                long total = 0;
                for (long price : cart.values()) {
                    total += price;
                }
                System.out.println("Total: " + total);
            }
        }
    }
}
