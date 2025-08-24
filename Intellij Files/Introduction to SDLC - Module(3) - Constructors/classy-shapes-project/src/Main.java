public class Main {
    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle(5.0, 3.0);

        Circle circle1 = new Circle(4.0);

        double RectangleArea = ShapeMetricCalculator.calculateRectangleArea(rectangle1);

        double CircleArea = ShapeMetricCalculator.calculateCircleArea(circle1);

        System.out.println("Rectangle Area: " + RectangleArea);
        System.out.println("Circle Area: " + CircleArea);
    }
}
