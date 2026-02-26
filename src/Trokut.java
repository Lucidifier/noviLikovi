public class Trokut extends GeometrijskiLik {
    private double stranicaA;
    private double stranicaB;
    private double stranicaC;
    private double opseg;
    private double povrsina;

    public Trokut(String naziv, double stranicaA, double stranicaB, double stranicaC) {
        super(naziv);
        this.stranicaA = stranicaA;
        this.stranicaB = stranicaB;
        this.stranicaC = stranicaC;
        this.povrsina =  povrsina();
        this.opseg = opseg();
    }

    public double getStranicaA() {
        return stranicaA;
    }
    public double getStranicaB() {
        return stranicaB;
    }
    public double getOpseg() {
        return opseg;
    }
    public double getStranicaC() {
        return stranicaC;
    }
    public double getPovrsina() {
        return povrsina;
    }

    @Override
    public double opseg()  {
       return this.stranicaA + this.stranicaB + this.stranicaC;
    }
    @Override
    public double povrsina()  {
        double poluopseg = (stranicaA + stranicaB + stranicaC)  / 2;
        return Math.sqrt(poluopseg * (poluopseg - stranicaA) * (poluopseg - stranicaB) * (poluopseg - stranicaC));
    }
}
