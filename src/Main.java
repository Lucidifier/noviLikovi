public class Main {
    public static void main(String...args) {
        Krug k1 = new Krug("k1", 10);
        System.out.println(k1.getOpseg());
        System.out.println(k1.getPovrsina());

        Pravokutnik p1 = new Pravokutnik("p1", 5, 10);
        System.out.println(p1.getOpseg());
        System.out.println(p1.getPovrsina());

        Trokut t1 = new Trokut("t1", 5, 7, 10);
        System.out.println(t1.getOpseg());
        System.out.println(t1.getPovrsina());
    }
}
