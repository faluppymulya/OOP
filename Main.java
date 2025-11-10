public class Main {
    public static void main(String[] args) {
        Segitigaa s = new Segitigaa(10, 6, 5, 6, 7);
        System.out.println("Segitiga:");
        System.out.println("Luas = " + s.getLuas());
        System.out.println("Keliling = " + s.getKeliling());

        Persegi p = new Persegi(5);
        System.out.println("\nPersegi:");
        System.out.println("Luas = " + p.getLuas());
        System.out.println("Keliling = " + p.getKeliling());

        Lingkaran l = new Lingkaran(7);
        System.out.println("\nLingkaran:");
        System.out.printf("Luas = %.3f\n", l.getLuas());
        System.out.printf("Keliling = %.3f\n", l.getKeliling());
    }
}
