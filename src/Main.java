public class Main {
    public static void main(String[] args) {
        PetriDish d = new PetriDish("Test", 4);
        d.add(new Microbe("Big", "E.coli", 90, 1.0));
        d.add(new Microbe("Weak", "E.coli", 2, 2.0));
        System.out.println(d.tick());          // 1   (Big поделился)
        System.out.println(d.getCount());      // 3
        System.out.println(d.countAlive());    // 2   (Weak умер)
        System.out.println(d.removeDead());    // 1
        System.out.println(d.getCount());      // 2
        System.out.println(d.get(0));          // Big ... energy 43 ...
        System.out.println(d.get(1));          // Big-g2 ... gen 2 | energy 43 ...
        System.out.println(d.get(2));          // null
    }
}
