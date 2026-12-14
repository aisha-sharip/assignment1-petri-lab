
public class PetriTests {

    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        System.out.println("=== NORMAL CASES ===");

        Microbe m = new Microbe("Bob", "E.coli", 60, 1.5);

        check("Constructor values",
                m.getName().equals("Bob")
                        && m.getSpecies().equals("E.coli")
                        && m.getEnergy() == 60
                        && m.getSize() == 1.5
                        && m.getGeneration() == 1
                        && m.isAlive());

        check("Default constructor",
                new Microbe("A", "B").getEnergy() == 50
                        && new Microbe("A", "B").getSize() == 1.0);

        check("Valid name",
                m.setName("Alice")
                        && m.getName().equals("Alice"));

        check("Valid size",
                m.setSize(2.0)
                        && m.getSize() == 2.0);

        check("Eat food",
                m.eat(20) && m.getEnergy() == 80);

        check("Metabolism",
                m.metabolism() == 6);

        m.live();

        check("Live decreases energy",
                m.getEnergy() == 74);

        Microbe parent = new Microbe("Bob", "E.coli", 81, 1.0);
        Microbe daughter = parent.divide();

        check("Division",
                daughter != null
                        && parent.getEnergy() == 40
                        && daughter.getEnergy() == 40
                        && daughter.getGeneration() == 2
                        && daughter.getName().equals("Bob-g2")
                        && daughter.getSpecies().equals("E.coli")
                        && daughter.getSize() == 1.0);

        PetriDish dish = new PetriDish("Test Dish", 5);

        check("Add microbe",
                dish.add(parent)
                        && dish.getCount() == 1
                        && dish.get(0) == parent);

        dish.add(daughter);

        check("Strongest first on tie",
                dish.strongest() == parent);

        check("Average energy",
                dish.averageEnergy() == 40.0);

        dish.feedAll(10);

        check("Feed all",
                parent.getEnergy() == 50
                        && daughter.getEnergy() == 50);

        PetriDish growing = new PetriDish("Growing", 3);
        growing.add(new Microbe("A", "B", 100, 1.0));

        check("Tick and daughter energy",
                growing.tick() == 1
                        && growing.getTickNumber() == 1
                        && growing.getCount() == 2
                        && growing.get(1).getEnergy() == 48);

        PetriDish compact = new PetriDish("Compact", 5);

        Microbe first = new Microbe("First", "A");
        Microbe dead = new Microbe("Dead", "A", 0, 1.0);
        Microbe last = new Microbe("Last", "A");

        dead.live();

        compact.add(first);
        compact.add(dead);
        compact.add(last);

        check("Remove dead and preserve order",
                compact.removeDead() == 1
                        && compact.getCount() == 2
                        && compact.get(0) == first
                        && compact.get(1) == last
                        && compact.get(2) == null);

        System.out.println("\n=== BOUNDARY CASES ===");

        Microbe zero = new Microbe("Zero", "A", 0, 1.0);

        check("Zero energy initially alive",
                zero.getEnergy() == 0 && zero.isAlive());

        zero.live();

        check("Zero energy after live",
                !zero.isAlive() && zero.getEnergy() == 0);

        Microbe max = new Microbe("Max", "A", 90, 1.0);

        max.eat(Integer.MAX_VALUE);

        check("Energy capped at 100",
                max.getEnergy() == 100);

        check("Minimum size",
                new Microbe("A", "B", 50, 0.5)
                        .getSize() == 0.5);

        check("Maximum size",
                new Microbe("A", "B", 50, 10.0)
                        .getSize() == 10.0);

        check("Division threshold",
                new Microbe("A", "B", 80, 1.0).canDivide()
                        && !new Microbe("A", "B", 79, 1.0).canDivide());

        PetriDish full = new PetriDish("Full", 1);

        Microbe fullParent = new Microbe("A", "B", 100, 1.0);
        full.add(fullParent);

        check("Full dish division",
                full.tick() == 0
                        && full.getCount() == 1
                        && fullParent.getEnergy() == 48);

        PetriDish empty = new PetriDish("Empty", 10);

        check("Empty dish",
                empty.averageEnergy() == 0.0
                        && empty.strongest() == null
                        && empty.countAlive() == 0);

        System.out.println("\n=== INVALID CASES ===");

        Microbe invalid = new Microbe(null, " ", 500, -3);

        check("Invalid constructor values",
                invalid.getName().equals("microbe")
                        && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50
                        && invalid.getSize() == 1.0);

        check("NaN size constructor",
                new Microbe("A", "B", 50, Double.NaN)
                        .getSize() == 1.0);

        check("Invalid name rejected",
                !invalid.setName(" ")
                        && invalid.getName().equals("microbe"));

        check("Invalid size rejected",
                !invalid.setSize(Double.NaN)
                        && !invalid.setSize(11.0)
                        && invalid.getSize() == 1.0);

        check("Invalid food rejected",
                !invalid.eat(-10)
                        && !invalid.eat(0)
                        && invalid.getEnergy() == 50);

        check("Dead microbe cannot eat or divide",
                !zero.eat(100)
                        && zero.divide() == null
                        && zero.getEnergy() == 0);

        PetriDish invalidDish = new PetriDish(null, 0);

        check("Invalid dish constructor",
                invalidDish.getLabel().equals("dish")
                        && invalidDish.getCapacity() == 10);

        check("Invalid add and get",
                !invalidDish.add(null)
                        && invalidDish.get(-1) == null
                        && invalidDish.get(0) == null
                        && !full.add(m));

        System.out.println("\n=== TEST RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
