package pl.kalkulator.zespolony;

public class Complex {
    private final double re;
    private final double im;

    public Complex(double re, double im) {
        this.re = re;
        this.im = im;
    }

    public Complex plus(Complex x) {
        return new Complex(this.re + x.re, this.im + x.im);
    }

    public Complex minus(Complex x) {
        return new Complex(this.re - x.re, this.im - x.im);
    }

    public Complex mnoz(Complex x) {
        return new Complex(this.re * x.re - this.im * x.im, this.re * x.im + this.im * x.re);
    }

    public Complex sprzez() {
        return new Complex(re, -im);
    }

    public Complex div(Complex x) {
        double mianownik = x.re * x.re + x.im * x.im;
        if (mianownik == 0) {
            throw new ArithmeticException("Dzielenie przez 0 jest zakazane");
        }
        Complex licznik = this.mnoz(x.sprzez());
        return new Complex(licznik.re / mianownik, licznik.im / mianownik);
    }

    public double abs() {
        return Math.sqrt(re * re + im * im);
    }

    public double faza() {
        return Math.atan2(im, re);
    }

    @Override
    public String toString() {
        if (im == 0) return String.format("%.2f", re);
        if (re == 0) return String.format("%.2fj", im);
        return String.format("%.2f %s %.2fj", re, (im < 0 ? "-" : "+"), Math.abs(im));
    }
}