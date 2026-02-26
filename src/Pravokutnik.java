public class Pravokutnik extends GeometrijskiLik {
    private double stranicaA;
    private double stranicaB;
    private double opseg;
    private double povrsina;

    public Pravokutnik(String naziv, double stranicaA, double stranicaB) {
        super(naziv);
        this.stranicaA = stranicaA;
        this.stranicaB = stranicaB;
        this.opseg = opseg();
        this.povrsina = povrsina();
    }
    public String getNaziv()  {
        return this.naziv;
    }
    public double getStranicaA() {
        return this.stranicaA;
    }
    public double getStranicaB() {
        return this.stranicaB;
    }
    public double getOpseg() {
        return this.opseg;
    }
    public double getPovrsina() {
        return this.povrsina;
    }

    @Override
    public double opseg() {
        return 2 * (this.stranicaA  + this.stranicaB);
    }

    @Override
    public double povrsina() {
        return this.stranicaA * this.stranicaB;
    }
}
