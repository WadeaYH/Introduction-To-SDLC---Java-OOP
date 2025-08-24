import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Car myFirstCar = new Car();

        myFirstCar.make = "Toyota";
        myFirstCar.model = "Corolla";
        myFirstCar.color = "Black";
        myFirstCar.year = 2019;

        System.out.println(myFirstCar.getCarDetails());

//        System.out.println("Enter the number of cars you have: ");
//        int lengthl = input.nextInt();
//        input.nextLine(); // consume newline
//
//        Car[] cars = new Car[lengthl];
/*
        for (int i = 0; i < cars.length; i++) {
            cars[i] = new Car();
            System.out.println("--- Enter Car Details: " + (i + 1) + " ---");

            System.out.println("Enter Car Make: ");
            cars[i].make = input.nextLine();

            System.out.println("Enter Car Model: ");
            cars[i].model = input.nextLine();

            System.out.println("Enter Car Color: ");
            cars[i].color = input.nextLine();

            System.out.println("Enter Car Year: ");
            cars[i].year = input.nextInt();
            input.nextLine(); // consume newline for next loop

            System.out.println(cars[i].getCarDetails());
        }
*/

        //System.out.println(cars[0].carAge());

        ArrayList<String> jj = new ArrayList<>();

        jj.add("Toyota");

        Car car4 = new Car();
        System.out.printf(car4.getCarDetails());
    }
}