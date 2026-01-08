import java.util.Scanner;

    // Base class Polygon
     class Polygon {
        private int sideLength;

        // Method to set the length of sides
        public void setSideLength(int sideLength) {
            this.sideLength = sideLength;
        }

        // Method to get the length of sides
        public int getSideLength() {
            return sideLength;
        }
    }

    // Derived class Square
    class Square extends Polygon {

        protected int squareArea() {
            int side = getSideLength();
            return side * side;
        }
    }

    public class Main {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int sideLength = scanner.nextInt();

            // Create an instance of Square
            Square squarry = new Square();

            // Set the side length
            squarry.setSideLength(sideLength);

            // Calculate and print the area
            System.out.println(squarry.squareArea());
        }

    }

