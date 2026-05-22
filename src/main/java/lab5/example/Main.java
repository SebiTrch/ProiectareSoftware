package lab5.example;

public class Main {
    public static void main(String[] args) {
        NewIntCalculator intCalc = new NewIntCalculator();
        intCalc.init();
        intCalc.add(10).add(5).subtract(3).multiply(2);
        System.out.println(intCalc.result());

        DoubleCalculator doubleCalc = new DoubleCalculator();
        doubleCalc.init();
        doubleCalc.add(10.0).add(5.0).subtract(3.3).multiply(2.2);
        System.out.println(doubleCalc.result());
    }
}