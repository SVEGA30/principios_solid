package co.edu.uniquindio;


public class AreaCalculator {
    public double sum(Shape[] shapes) {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.getArea(); 
        }
        return Math.round(totalArea * 100.0) / 100.0;
    }
}
