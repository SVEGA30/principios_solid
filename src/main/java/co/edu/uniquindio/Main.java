package co.edu.uniquindio;



public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Rectangle(7, 5),
            new Circle(4),
            new Triangle(9, 3)
        };

        AreaCalculator calculator = new AreaCalculator();
        double totalArea = calculator.sum(shapes);

        System.out.println("Área total: " + totalArea);
    }
}
