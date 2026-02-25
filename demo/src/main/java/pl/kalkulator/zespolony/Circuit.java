package pl.kalkulator.zespolony;
import pl.kalkulator.zespolony.Complex;


public class Circuit {
    //Dodac pozniej zamiane jednostki zmiennych do liczenia r
    public static Complex ofResistor(double r) {
        return new Complex(r, 0);
    }
    public static Complex ofInductor(double l, double f) {
        double omega = 2 * Math.PI * f;
        return new Complex(0, omega * l);
    }
    public static Complex ofCapacitor(double c, double f) {
        double omega = 2 * Math.PI * f;
        if (omega * c == 0) {
            throw new ArithmeticException("Częstotliwość lub pojemność nie może być równa 0!");
        }
        return new Complex(0, -1 / (omega * c));
    }
    public static Complex szeregowy(Complex z1, Complex z2){
        return z1.plus(z2);
    }
    public static Complex rownolegly(Complex z1, Complex z2){
        Complex iloczyn = z1.mnoz(z2);
        Complex suma =z1.plus(z2);
        return iloczyn.div(suma);
    }
    public static Complex obliczMoc(double uRms, Complex zZastepcze){
        double u2=uRms*uRms;
        Complex napiecieKwadrat = new Complex(u2,0);
        return napiecieKwadrat.div(zZastepcze.sprzez());
    }
    public static String raportMocy(double uRms, Complex zTotal) {
    Complex s = obliczMoc(uRms, zTotal);
    double p = s.re;
    double q = s.im;
    double s_mod = s.mod();
    double cosPhi = Math.cos(s.faza());

    return String.format("P = %.2f W\nQ = %.2f var\nS = %.2f VA\ncosφ = %.2f", 
                         p, q, s_mod, cosPhi);
}
}
