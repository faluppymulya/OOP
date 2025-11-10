public class Segitigaa {
    private double alas;
    private double tinggi;
    private double sisi1, sisi2, sisi3;

    public Segitigaa() {
        alas = 0;
        tinggi = 0;
        sisi1 = sisi2 = sisi3 = 0;
    }
    public Segitigaa(double alas, double tinggi, double sisi1, double sisi2, double sisi3) {
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisi1 = sisi1;
        this.sisi2 = sisi2;
        this.sisi3 = sisi3;
    }
    public void setAlas(double alas) {this.alas = alas;}
    public void setTinggi(double tinggi) {this.tinggi = tinggi;}
    public void setSisi(double s1, double s2, double s3) {
        sisi1 = s1; sisi2 = s2; sisi3 = s3;
    }
    public double getLuas() {
        return 0.5*alas*tinggi;
    }
    public double getKeliling() {
        return sisi1 + sisi2 + sisi3;
    }
}
