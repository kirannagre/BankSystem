package Javaclass;




class DistanceCalculator {

    // 1D distance
    public double calculateDistance(int x1, int x2) {
        return Math.abs(x2 - x1);
    }

    // 2D distance
    public double calculateDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // 3D distance
    public double calculateDistance(int x1, int y1, int z1, int x2, int y2, int z2) {
        return Math.sqrt(
            Math.pow(x2 - x1, 2) + 
            Math.pow(y2 - y1, 2) + 
            Math.pow(z2 - z1, 2)
        );
    }
}

public class DistanceDemo {
    public static void main(String[] args) {
        DistanceCalculator calculator = new DistanceCalculator();

        // 1D Distance
        double d1 = calculator.calculateDistance(10, 25);
        System.out.println("Distance in 1D: " + d1);

        // 2D Distance
        double d2 = calculator.calculateDistance(2, 3, 7, 9);
        System.out.println("Distance in 2D: " + d2);

        // 3D Distance
        double d3 = calculator.calculateDistance(1, 2, 3, 4, 6, 8);
        System.out.println("Distance in 3D: " + d3);
    }
}
