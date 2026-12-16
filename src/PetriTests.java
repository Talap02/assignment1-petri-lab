public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {  //  normal cases
        Microbe m1 = new Microbe("Bob", "E.coli", 60, 1.0);
        check("Normal: valid constructor fields",
                m1.getName().equals("Bob") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 1.0
                        && m1.getGeneration() == 1 && m1.isAlive());

        m1.eat(25);
        check("Normal: eat increases energy", m1.getEnergy() == 85);

        Microbe daughter = m1.divide();
        check("Normal: divide splits energy and sets generation",
                daughter != null && m1.getEnergy() == 42 && daughter.getEnergy() == 42
                        && daughter.getGeneration() == 2 && daughter.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("LabDish", 5);
        dish.add(m1);
        dish.add(daughter);
        check("Normal: dish add and countAlive", dish.getCount() == 2 && dish.countAlive() == 2);

        Microbe zeroEnergy = new Microbe("Zero", "Bacillus", 0, 0.5);         // boundary/extreme cases
        check("Boundary: energy 0 stays alive until live()",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.isAlive() && zeroEnergy.getSize() == 0.5);

        zeroEnergy.live();
        check("Boundary: live() at 0 energy kills microbe",
                !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe capTest = new Microbe("Cap", "E.coli", 90, 10.0);
        capTest.eat(Integer.MAX_VALUE);
        check("Boundary: eat caps at 100 without int overflow", capTest.getEnergy() == 100);

        Microbe edgeDivide = new Microbe("Edge", "E.coli", 80, 1.0);
        check("Boundary: energy 80 canDivide is true", edgeDivide.canDivide());

        PetriDish tinyDish = new PetriDish("Tiny", 1);
        tinyDish.add(edgeDivide);
        check("Boundary: full dish rejects extra add", !tinyDish.add(capTest));

        Microbe invalid = new Microbe("   ", null, 500, -3.0);         // invalid cases
        check("Invalid: constructor replaces bad inputs with defaults",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("Invalid: setName rejects blank and keeps old name",
                !invalid.setName("  ") && invalid.getName().equals("microbe"));

        check("Invalid: setSize rejects NaN and out-of-range",
                !invalid.setSize(Double.NaN) && !invalid.setSize(12.5) && invalid.getSize() == 1.0);

        check("Invalid: eat rejects negative food and dead microbe",
                !invalid.eat(-10) && !zeroEnergy.eat(20));

        PetriDish badDish = new PetriDish("", -5);
        check("Invalid: dish defaults label and capacity, rejects null add",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && !badDish.add(null));

        System.out.println("\nSummary: " + passed + " passed, " + failed + " failed");
    }
}
