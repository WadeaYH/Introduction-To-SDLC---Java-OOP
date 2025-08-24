public class Car extends Vehicle {
    String plate;

    public Car(String model ,String color, int wheels, int enginePower, int gear, String plate) {
        super(model, color, wheels, enginePower, gear);
        this.plate = plate;
    }

    public void speedUp() {
        this.accelerate();
    }

    public void brake(int speed) {
        this.enginePower -= speed;
    }

    public String toString() {
        return "\n" + super.getDetails() + "\nplate : " + plate;
    }
}
