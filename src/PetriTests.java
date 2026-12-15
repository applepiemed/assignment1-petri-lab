public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAILED " + name);
        }
    }

    public static void main(String[] args) {
        Microbe a = new Microbe("MeNormal1", "E.coli", 50, 1.0);
        a.eat(20);
        check("eating adds energy", a.getEnergy() == 70);

        Microbe d = new Microbe("MeNormal2", "E.coli", 70, 1.5);
        d.eat(20);
        check("metabolism 1.5 is 5", d.metabolism() == 5);

        PetriDish dish1 = new PetriDish("Normal", 5);
        check("adding to dish works", dish1.add(new Microbe("Normalik", "E.coli")) && dish1.getCount() == 1);

        Microbe b = new Microbe("MeBoundary", "E.coli", 0, 1.0);
        check("energy 0 is valid", b.getEnergy() == 0 && b.isAlive());

        Microbe e80 = new Microbe("E", "E.coli", 80, 1.0);
        check("canDivide at exactly 80", e80.canDivide());

        Microbe s = new Microbe("S", "E.coli");
        check("size 0.5 and 10.0 accepted", s.setSize(0.5) && s.setSize(10.0));

        Microbe c = new Microbe(" ", "E.coli");
        check("no name becomes microbe", c.getName().equals("microbe"));

        Microbe n = new Microbe("N", "E.coli");
        check("NaN size rejected", !n.setSize(Double.NaN) && n.getSize() == 1.0);

        Microbe h = new Microbe("H", "E.coli");
        check("negative food rejected", !h.eat(-5) && h.getEnergy() == 50);

        Microbe big = new Microbe("Q", "E.coli", 500, 1.0);
        check("energy 500 becomes 50", big.getEnergy() == 50);


        System.out.println("Passed| " + passed + ", Failed| " + failed);
    }
}

