package lab6.advanced;

public class Lab5Adv {
    static void main(String[] args) {
        NewIntCalculator calculator = new NewIntCalculator();
        Integer resultInteger = calculator.init().add(10).add(5).subtract(3).multiply(2).divide(3).result();
        System.out.println("Integer: "+resultInteger);

        DoubleCalculator dCalculator = new DoubleCalculator();
        Double resultDouble = dCalculator.init().add(10.0).add(5.0).subtract(3.3).multiply(2.2).divide(3.0).result();
        System.out.println("Double: "+resultDouble);
    }
}
