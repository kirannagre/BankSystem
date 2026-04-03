import java.util.Scanner;

public class myclass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Entertr:");

        if (sc.hasNextBoolean()) {
            boolean s = sc.nextBoolean();
            System.out.println("ha: " + s);

            if (s) {
                System.out.println("yes.");
            } else {
                System.out.println("no.");
            }

        } else {
            System.out.println("Invalid.");
        }

        sc.close();
    }
}
