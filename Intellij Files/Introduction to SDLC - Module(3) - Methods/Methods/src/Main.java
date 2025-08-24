//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static String[] full_name;
    public static void status(){
        System.out.println("Battery Level: 100%");
    }
    public static int status(int num){
        return num;
    }


    public static void main(String[] args) {
        status();
        full_name = new String[5];
        full_name[0] = "Battery Level: 100%";
        full_name[1] = "Battery Level: 90%";
        full_name[2] = "Battery Level: 80%";
        full_name[3] = "Battery Level: 70%";
        full_name[4] = "Battery Level: 60%";
        System.out.println("Battery Level: " + status(95) + "%");
    }
}