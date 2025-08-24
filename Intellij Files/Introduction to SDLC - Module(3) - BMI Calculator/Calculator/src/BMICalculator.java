// BMICalculator class is a utility class that's used to calculate the BMI value in both Imperial and Metric systems
public class BMICalculator {

    // Please declare 4 attributes/properties to represent weight in pounds, height in inches, weight in kilos and height in meters
    double weightInPounds;
    double heightInInches;
    double weightInKilos;
    double heightInMeters;


    // Please use this default no arguments constructor to initialize the 4 properties to some initial values
    public BMICalculator() {
        this.weightInPounds = 0.0;
        this.heightInInches = 0.0;
        this.weightInKilos = 0.0;
        this.heightInMeters = 0.0;
    }

    // Overloaded methods expected by the tests:
    public double calculateBmiImperial(double weightInPounds, double heightInInches) {
        return 703.0 * weightInPounds / (heightInInches * heightInInches);
    }

    public double calculateBmiMetric(double weightInKilos, double heightInMeters) {
        return weightInKilos / (heightInMeters * heightInMeters);
    }


    // Please implement the getBMICategory() method so that it takes the BMI value and returns the BMI category based on it
    public String getBMICategory(double bmi) {
        if (bmi < 18.5)
            return "Underweight";
        else if (bmi < 25.0)
            return "Normal weight";
        else if (bmi < 30.0)
            return "Overweight";
        else
            return "Obese";
    }
}
