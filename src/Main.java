public class Main {
    public static void main(String[] args) {
        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.5);
        System.out.println(bob.metabolism());        // 5
        System.out.println(bob.eat(2_000_000_000));  // true
        System.out.println(bob.getEnergy());         // 100
        System.out.println(bob.eat(-5));             // false

        Microbe kid = bob.divide();
        System.out.println(bob);
        System.out.println(kid);
        System.out.println(kid.divide());            // null

        Microbe weak = new Microbe("Weak", "E.coli", 4, 2.0);
        weak.live();
        System.out.println(weak);
        System.out.println(weak.eat(10));            // false
    }
}
