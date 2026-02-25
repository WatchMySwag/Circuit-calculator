package pl.kalkulator.zespolony;

public class Complex {
    final double re;
    final double im;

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

    public double mod() {
        return Math.sqrt(re * re + im * im);
    }

    public double faza() {
        return Math.atan2(im, re);
    }
    
    public String polarNumbers(int precision) { //!!! przy GUI trzeba poprawic
        double z = this.mod();
        double phi = this.faza();
        String format = "%." + precision + "f";
        return String.format(format + " ∠ " + format + " rad", z, phi);
    }
    public String polarTrignometry(int precision){ //UPIEKNIENIE DO ZNANYCH KATOW
        double z = this.mod();
        double phi = this.faza();
        String format = "%." + precision + "f";
        return String.format(format + " * (cos(" + format + ") + j*sin(" + format + "))", z, phi, phi);
    }
    public String polarEuler(int precision){
        double z = this.mod();
        double phi = this.faza();
        String format = "%." + precision + "f";
        return String.format(format + "e^(j" + format + ")", z, phi);
    }
    
    @Override
    public String toString() {
        if (im == 0) return String.format("%.2f", re);
        if (re == 0) return String.format("%.2fj", im);
        return String.format("%.2f %s %.2fj", re, (im < 0 ? "-" : "+"), Math.abs(im));
    }
}