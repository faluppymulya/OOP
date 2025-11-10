class Persegi {
    private double sisi;
    public Persegi() {
        sisi = 0;
    }
    public Persegi(double sisi){
        this.sisi = sisi;
    }
    public void setSisi(double sisi){
        this.sisi = sisi;
    }
    public double getLuas(){
        return sisi*sisi;
    }
    public double getKeliling(){
        return 4*sisi;
    }
}
