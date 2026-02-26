public class Krug extends GeometrijskiLik {
    private double radius;

    public Krug(String naziv, double radius) {
        super(naziv);
        this.radius = radius;
    }

    public String getNaziv()  {
        return this.naziv;
    }
    public double getRadius() {
        return this.radius;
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
