public class Car {
    String make;
    String model;
    String color;
    int year;

    public String getCarDetails() {
        return make + " " + model + " " + color + " " + year;
    }

    public int carAge(){
        return (2025 - year);
    }

}