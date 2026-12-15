public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish1", 15);

        Microbe invalid = new Microbe("   ", "", -10, -2.0);
        System.out.println("Invalid microbe: " + invalid);

        dish.add(new Microbe("Tagir", "Bacillus", 80, 1.0));
        dish.add(new Microbe("Alikhan", "Coccus", 65, 1.5));
        dish.add(new Microbe("Yerassyl", "Spirillum", 70, 0.5));
        dish.add(new Microbe("Nurtaza", "E. coli", 60, 1.0));
        dish.add(new Microbe("Doomed", "Vibrio", 5, 3.0));

        System.out.println("Initial: " + dish);
        dish.printReport();

        for (int t = 1; t <= 8; t++) {
            if (t == 2 || t == 5) {
                dish.feedAll(20);
            }

            int born = dish.tick();
            int removed = 0;
            if (t == 4 || t == 8) {
                removed = dish.removeDead();
            }

            System.out.println("Tick " + t + " | born: " + born + " | removed: " + removed + " | " + dish);
            dish.printReport();
        }
    }
}