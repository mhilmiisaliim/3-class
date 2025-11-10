

class Segitiga{
    double alas, tinggi, miring;
    Segitiga(double a, double t, double m){
        this.alas = a;
        this.tinggi = t;
        this.miring = m;
    }
    double getLuas(){
        return (alas * tinggi) / 2;
    }
    double getKeliling(){
        double miring = Math.sqrt((alas * alas) + (tinggi * tinggi));
        return alas + tinggi + miring;
    }
}

class Persegi{
    double sisi;
    Persegi(double s){
        this.sisi = s;
    }
    double getLuas(){
        return sisi * sisi;
    }
    double getKeliling(){
        return 4 * sisi;
    }   
}

class Lingkaran{
    double jariJari;
    Lingkaran(double r){
        this.jariJari = r;
    }
    double getLuas(){
        return Math.PI * jariJari * jariJari;
    }
    double getKeliling(){
        return 2 * Math.PI * jariJari;
    }
}

public class Latihan {
    public static void main(String[] args) {
        Segitiga segitiga = new Segitiga( 3, 4, 5);
        Persegi persegi = new Persegi(5);
        Lingkaran lingkaran 
        = new Lingkaran(7);

        System.out.println("Segitiga:");
        System.out.println("Luas: " + segitiga.getLuas());
        System.out.println("Keliling: " + segitiga.getKeliling());

        System.out.println("\nPersegi:");
        System.out.println("Luas: " + persegi.getLuas());
        System.out.println("Keliling: " + persegi.getKeliling());

        System.out.println("\nLingkaran:");
        System.out.println("Luas: " + lingkaran.getLuas());
        System.out.println("Keliling: " + lingkaran.getKeliling());
    }
}