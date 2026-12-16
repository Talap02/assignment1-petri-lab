public class Main {
    public static void main(String[] args) {
        Microbe invalidMicrobe = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input microbe: " + invalidMicrobe);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Talap", "E.coli", 75, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 85, 1.2));
        dish.add(new Microbe("Titan", "Bacillus", 60, 4.5));
        dish.add(new Microbe("Tiny", "Micrococcus", 70, 0.5));
        dish.add(new Microbe("Atlas", "Bacillus", 65, 3.0));
        dish.add(invalidMicrobe);

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 9; t++) {
            if (t <= 2) {
                dish.feedAll(20);
                System.out.println(">> Fed all microbes (+20)");
            } else {
                System.out.println(">> No feeding (starvation phase)");
            }

            int born = dish.tick();
            System.out.println(">> New daughters added: " + born);
            dish.printReport();

            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println(">> Removed dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("=== Final Summary ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
