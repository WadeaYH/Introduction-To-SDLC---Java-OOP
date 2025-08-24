public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("BMW", "Black", 4, 2500, 7);
        Car car = new Car("Audi", "Red", 4, 2500, 7, "Gta");

        System.out.println(car.toString());
        System.out.println("\n\n\n\n");
        System.out.println(vehicle.getDetails());

        car.accelerate();
        System.out.println(car.toString());

        car.brake();
        car.brake(5);


        System.out.println("انا مرتاحلك يوديع فراح يشتغل الكود 😔❤️");
    }
}
