import stakeHolder.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
//        Scanner input = new Scanner(System.in);
//        Student std =  new Student("Ehab" , 19);
//        System.out.println(std.getName());
//        int     i;
//        i = 0;
//        increase(i);
//
//        String res = std.getName().substring(0,3);
//
//        System.out.println("\n");
//        int num = 20;
//        System.out.println("I love Ehab " + (10 >= 11));
//
//        String nameMe1 = "Fuck";
//        String nameMe2 = "fuck";
//        boolean b = nameMe1.equals(nameMe2);
//        System.out.println(b);
//
//        System.out.println("Write Your Name: ");
//        int output = input.nextInt();
//        System.out.println(output);


        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        double number_1 = input.nextInt();
        System.out.println("Please enter the second number: ");
        double number_2 = input.nextInt();
        double result = 0;
        System.out.println("Please enter the operator type: ");
        String operator = input.next();

        switch (operator)
        {
            case "+":{
                result = number_1 + number_2;
                System.out.println("The reulst is: " + result);
                break;
            }
            case "-": {
                result = number_1 - number_2;
                System.out.println("The reulst is: " + result);
                break;
            }
            case "*": {
                result = number_1 * number_2;
                System.out.println("The reulst is: " + result);
                break;
            }
            case "/": {
                result = number_1 / number_2;
                System.out.println("The reulst is: " + result);
                break;
            }
            default: {
                System.out.println(operator + " is not a valid operator");
            }

        }
        ArrayList<String> days = new ArrayList<>();
        days.add("Sunday");
        days.add("Monday");
        
    }
    public static void increase(int  j){
        j+=1;
        System.out.println(j);
    }
}