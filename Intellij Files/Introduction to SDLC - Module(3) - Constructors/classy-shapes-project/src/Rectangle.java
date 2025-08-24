public class Rectangle {
    double length;
    double width;

    public Rectangle() {
        this.length = 0.0;
        this.width = 0.0;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public String toString() {
        return "Rectangle{" + "length=" + length + ", width=" + width + '}';
    }
}
