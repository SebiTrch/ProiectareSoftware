package lab5.example;

public class AdvancedCalculator extends Calculator {

    public AdvancedCalculator() {
        super();
    }

    public AdvancedCalculator(double x) {
        super(x);
    }

    public AdvancedCalculator impartire(double x) {
        if (x == 0) {
            throw new RuntimeException("Nu se poate imparti la 0!");
        }
        rezultat /= x;
        return this;
    }

    public AdvancedCalculator putere(double x) {
        rezultat = Math.pow(rezultat, x);
        return this;
    }

    public AdvancedCalculator radical(double n) {
        if (n == 0) {
            throw new RuntimeException("Ordinul radicalului nu poate fi 0!");
        }
        if (rezultat < 0 && n % 2 == 0) {
            throw new RuntimeException("Nu se poate extrage radical dintr-un numar negativ!");
        }
        rezultat = Math.pow(rezultat, 1.0 / n);
        return this;
    }
}