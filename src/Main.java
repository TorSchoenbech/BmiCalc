public class Main {
    public static void main(String[] args) {
        double height = 1.80;
        double weight = 64.0;
        double bmi = BmiCalc.calculateBmi(height, weight);
        System.out.println("your bmi is: " + bmi);
    }
}
