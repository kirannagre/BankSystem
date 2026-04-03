package Project;

public class PatternA {
    public static void main(String[] args) {

        int n = 7; // better odd height for symmetric 'A'
        
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                // Logic for the pattern A
                if (i == 0 && j > 0 && j < n - 1)        // top horizontal line
                    System.out.print("*");
                else if (i == n / 2)                     // middle horizontal line
                    System.out.print("*");
                else if (j == 0 && i > 0)                // left vertical slant
                    System.out.print("*");
                else if (j == n - 1 && i > 0)            // right vertical slant
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.println(); // ← print newline after each row
        }
    }
}
