public class Main {
    public static void main(String[] args) {
        PetriDish small = new PetriDish("A", 2);
        System.out.println(small.getLabel() + " " + small.getCapacity()); // A 2
        System.out.println(small.add(new Microbe("X", "E.coli")));        // true
        System.out.println(small.add(null));                               // false
        System.out.println(small.add(new Microbe("Y", "E.coli")));        // true
        System.out.println(small.add(new Microbe("Z", "E.coli")));        // false
        System.out.println(small.getCount());
        System.out.println(small.get(1));                // Y E.coli gen 1 | energy 50 | ...
        System.out.println(small.get(5));                // null
        System.out.println(small.get(-1));               // null
        small.feedAll(10);
        System.out.println(small.get(0).getEnergy());    // 60
        System.out.println(small.countAlive());          // 2// 2          // false
    }
}
