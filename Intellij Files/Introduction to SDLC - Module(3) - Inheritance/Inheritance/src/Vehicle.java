public class Vehicle {
    String  model;
    String  color;
    int     wheels;
    int     enginePower;
    int     gear;


    public Vehicle() {
        this.model = "";
        this.color = "";
        this.wheels = 0;
        this.enginePower = 0;
        this.gear = 0;
    }

    public Vehicle(String model, String color, int wheels, int enginePower, int gear) {
        this.model = model;
        this.color = color;
        this.wheels = wheels;
        this.enginePower = enginePower;
        this.gear = gear;
    }

    public void accelerate() {
        this.enginePower += 12;
    }

    public void brake() {
        this.enginePower -= 12;
    }

    public String getDetails() {
        return ("Vehcile Model : " + model +"\nVehcile Color : " + color + "\nVehcile Wheels : " + wheels + "\nVehcile Engine Power : " + enginePower + "CC\nVehcile GEAR : " + gear);
    }

}
