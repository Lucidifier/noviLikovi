import java.util.ArrayList;

public abstract class GeometrijskiLik implements Comparable<GeometrijskiLik> {
    public String naziv;

    public GeometrijskiLik(String naziv) {
        this.naziv = naziv;
    }

    public abstract double  opseg();
    public abstract double povrsina();

    @Override
    public int compareTo(GeometrijskiLik other) {
        return Double.compare(this.povrsina(), other.povrsina());
    }

    @Override
    public String toString() {
        return this.naziv +  " povrsine " + povrsina();
    }
}
