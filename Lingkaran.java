class Lingkaran {
    private double r;
    public Lingkaran(){
        r = 0;
    }
    public Lingkaran(double r){
        this.r = r;
    }
    public void setR(double r){
        this.r = r;
    }
    public double getLuas(){
        return Math.PI*r*r;
    }
    public double getKeliling(){
        return 2*Math.PI*r;
    }
}