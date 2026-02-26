import java.util.ArrayList;

public class Main {
    public static void main(String...args) {
        Krug k1 = new Krug("k1", 10);
        Krug k2 = new Krug("k2", 20);

        Pravokutnik p1 = new Pravokutnik("p1", 5, 10);
        Pravokutnik p2 = new Pravokutnik("p2", 2, 7);

        Trokut t1 = new Trokut("t1", 5, 7, 10);
        Trokut t2 = new Trokut("t2", 3, 5, 8);

        ArrayList<GeometrijskiLik> GeoLikovi = new ArrayList<>();
        GeoLikovi.add(k1);
        GeoLikovi.add(k2);
        GeoLikovi.add(p1);
        GeoLikovi.add(p2);
        GeoLikovi.add(t1);
        GeoLikovi.add(t2);

        GeoLikovi.sort(null);

        System.out.println(GeoLikovi.toString());

    }
}
