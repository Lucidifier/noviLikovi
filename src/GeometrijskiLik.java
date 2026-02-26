public abstract class GeometrijskiLik {
    public String naziv;

    public GeometrijskiLik(String naziv) {
        this.naziv = naziv;
    }

    public abstract double  opseg();
    public abstract double povrsina();
}
