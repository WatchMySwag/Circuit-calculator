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
        System.out.println("Moduł z1:  " + z1.mod());
        System.out.println("Faza z1:   " + z1.faza() + " rad");
        System.out.println("Polarny luzem " + z1.polarNumbers(5) );
        System.out.println("Polarny tri " + z1.polarTrignometry(4) );
        System.out.println("Polarny e " + z1.polarEuler(4) );
        
        

    
    double R = 100.0;
    double L = 0.5;
    double f = 50.0;
    double U = 230.0;

    // 2. Tworzymy impedancje elementów
    Complex zR = Circuit.ofResistor(R);
    Complex zL = Circuit.ofInductor(L, f);

    // 3. Łączymy je szeregowo (Impedancja zastępcza)
    Complex zTotal = Circuit.szeregowy(zR, zL);

    // 4. Obliczamy Moc Pozorną Zespoloną
    Complex mocS = Circuit.obliczMoc(U, zTotal);

    // 5. WYŚWIETLAMY WYNIKI (Twoje "giga ładne" formatowanie)
    System.out.println("=== ANALIZA OBWODU RL ===");
    System.out.println("Impedancja Z: " + zTotal.polarNumbers(2));
    System.out.println("Postać wykładnicza Z: " + zTotal.polarEuler(4));
    
    System.out.println("\n=== TRÓJKĄT MOCY ===");
    System.out.println("Moc czynna P: " + String.format("%.2f", mocS.re) + " W");
    System.out.println("Moc bierna Q: " + String.format("%.2f", mocS.im) + " var");
    System.out.println("Moc pozorna |S|: " + String.format("%.2f", mocS.mod()) + " VA");
    
    double cosPhi = Math.cos(mocS.faza());
    System.out.println("Współczynnik mocy cos(phi): " + String.format("%.4f", cosPhi));
    
    if (cosPhi < 0.9) {
        System.out.println("Wskazówka: Niska wartość cos(phi). Wymagana kompensacja!");
    }
    }
}
