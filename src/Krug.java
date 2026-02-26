public class Krug extends GeometrijskiLik {
    private double radius;
    private double opseg;
    private double povrsina;

    public Krug(String naziv, double radius) {
        super(naziv);
        this.radius = radius;
        this.opseg = opseg();
        this.povrsina = povrsina();
    }

    public String getNaziv()  {
        return this.naziv;
    }
    public double getRadius() {
        return this.radius;
    }
    public double getOpseg() {
        return this.opseg;
    }
    public double getPovrsina() {
        return this.povrsina;
    }



    @Override
    public double opseg() {
        return 2 * Math.PI * radius;
    }
    @Override
    public double povrsina() {
        return  Math.PI * radius * radius;
    }

}
