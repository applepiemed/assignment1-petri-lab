public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe ("","E.coli", 500, -3);
        System.out.println("Invalid input: " + invalid);

        PetriDish dish = new PetriDish( "Dish A", 12);
        dish.add(new Microbe("Medina", "E.coli", 71, 1.0));
        dish.add(new Microbe("Meruert", "Bacillus",62, 1.3));
        dish.add(new Microbe("Nargiz", "E.coli",88, 0.8));
        dish.add(new Microbe("Shuga", "Bacillus",77, 1.1));
        dish.add(new Microbe("Medinabig", "E.coli",92, 3.8));
        dish.printReport();

        for(int m = 1; m <=8; m++ ){
            if(m<=3){
                dish.feedAll(10);
            }
            int born= dish.tick();
            System.out.println("Daughter born: "+ born);
            dish.printReport();
            dish.removeDead();
        }
        System.out.println();
        System.out.println(dish);
        System.out.println("Strongest: "+ dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
