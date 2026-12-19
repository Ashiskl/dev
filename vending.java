import java.util.*;

class Main {
    public static void main(String[] args) {

        HashMap<Integer, Integer> machine = new HashMap<>();

        machine.put(500, 1);
        machine.put(200, 0);
        machine.put(100, 1);
        machine.put(50, 1);
        machine.put(20, 25);
        machine.put(10, 3);
        machine.put(5, 0);
        machine.put(1, 500);

        HashMap<Integer, Integer> returned = new HashMap<>();

        int price = 273;
        int paid = 500;

        int change = paid - price;

        int n500 = Math.min(change / 500, machine.get(500));
        change = change - (n500 * 500);
        returned.put(500, n500);

        int n100 = Math.min(change / 100, machine.get(100));
        change = change - (n100 * 100);
        returned.put(100, n100);

        int n50 = Math.min(change / 50, machine.get(50));
        change = change - (n50 * 50);
        returned.put(50, n50);

        int n20 = Math.min(change / 20, machine.get(20));
        change = change - (n20 * 20);
        returned.put(20, n20);

        int n10 = Math.min(change / 10, machine.get(10));
        change = change - (n10 * 10);
        returned.put(10, n10);

        int n5 = Math.min(change / 5, machine.get(5));
        change = change - (n5 * 5);
        returned.put(5, n5);

        int n1 = Math.min(change / 1, machine.get(1));
        change = change - n1;
        returned.put(1, n1);

        if (change == 0) {
            System.out.println("Returned HashMap:");

            System.out.println(returned);
        } else {
            System.out.println("Cannot return exact change");
        }
    }
}