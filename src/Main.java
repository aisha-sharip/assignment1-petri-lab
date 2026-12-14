
public class Main {

    public static void main(String[] args) {

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Aisha", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "Bacillus", 90, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 60, 0.5));
        dish.add(new Microbe("Giant", "Bacillus", 20, 10.0));
        dish.add(new Microbe("Luna", "E.coli", 50, 2.0));

        Microbe invalid = new Microbe(
                "", "E.coli", 500, -3
        );

        System.out.println("Invalid input -> " + invalid);

        dish.add(invalid);

        System.out.println("\nINITIAL STATE");
        dish.printReport();

        for (int i = 1; i <= 8; i++) {

            System.out.println("\nTICK " + i);

            if (i <= 2) {
                dish.feedAll(20);
                System.out.println("Food added: 20");
            }

            int beforeAlive = dish.countAlive();

            int daughters = dish.tick();

            int deaths = beforeAlive + daughters
                    - dish.countAlive();

            System.out.println("New daughters: " + daughters);
            System.out.println("Deaths: " + deaths);

            dish.printReport();

            int removed = dish.removeDead();

            System.out.println("Removed dead: " + removed);
        }

        System.out.println("\nFINAL RESULT");

        System.out.println(dish);

        System.out.println(
                "Strongest: " + dish.strongest()
        );

        System.out.printf(
                "Average energy: %.1f%n",
                dish.averageEnergy()
        );
    }
}
