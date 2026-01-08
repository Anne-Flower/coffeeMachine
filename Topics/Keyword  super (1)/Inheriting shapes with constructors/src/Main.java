import java.util.Scanner;

// Define the base class Shape
class Shape {
    private String name;

    protected Shape(String name) {
        this.name = name;
    }

    protected String getName(){
        return name;
    }

}

// Define the derived class Rectangle
class Rectangle extends Shape {
    protected int width;
    protected int height;

    protected Rectangle(String name, int height, int width) {
        super(name);
        this.height = height;
        this.width = width;
    }

    protected int getHeight() {
        return height;
    }

    protected int getWidth() {
        return width;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String inputName = scanner.nextLine();
        int inputWidth = scanner.nextInt();
        int inputHeight = scanner.nextInt();

        Rectangle rectotot = new Rectangle( inputName,inputHeight, inputWidth);

        System.out.format("Name: %s", rectotot.getName());
        System.out.println();
        System.out.format("Width: %s", rectotot.getWidth() );
        System.out.println();
        System.out.format("Height: %s", rectotot.getHeight());

        // TODO: Read the shape's name, width, and height from the user input

        // TODO: Create a Rectangle object using the user input

        // TODO: Print out the rectangle's name, width, and height

    }
}