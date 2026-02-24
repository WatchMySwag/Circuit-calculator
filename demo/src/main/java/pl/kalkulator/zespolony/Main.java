package pl.kalkulator.zespolony;

public class Main {
    public static void main(String[] args) {
        Complex z1 = new Complex(5, 2);
        Complex z2 = new Complex(3, -4);
        System.out.println("Liczba 1: " + z1);
        System.out.println("Liczba 2: " + z2);
        System.out.println("-------------------------");
        System.out.println("Suma:      " + z1.plus(z2));
        System.out.println("Mnożenie:  " + z1.mnoz(z2));
        System.out.println("Dzielenie: " + z1.div(z2));
        System.out.println("Moduł z1:  " + z1.abs());
        System.out.println("Faza z1:   " + z1.faza() + " rad");
    }
}
