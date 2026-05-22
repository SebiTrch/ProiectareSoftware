package lab5.example;

public class Calculator {
    protected double rezultat;

    public Calculator() {
        rezultat = 0;
    }

    public Calculator(double x) {
        rezultat = x;
    }

    public Calculator adunare(double x) {
        rezultat += x;
        return this;
    }

    public Calculator scadere(double x) {
        rezultat -= x;
        return this;
    }

    public Calculator inmultire(double x) {
        rezultat *= x;
        return this;
    }

    public double getRezultat() {
        return rezultat;
    }
}