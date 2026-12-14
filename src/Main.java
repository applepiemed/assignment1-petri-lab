public class Main {
    public static void main(String[] args) {
        Microbe a = new Microbe("Bob", "E.coli", 70, 2.0);
        Microbe b = new Microbe("", "E.coli", 500, -3);
        Microbe c = new Microbe(null, null);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(a.setSize(Double.NaN));  // false
        System.out.println(a.setSize(10.0));         // true
    }
}
