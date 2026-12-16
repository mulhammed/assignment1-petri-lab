public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Petri Lab", 20);

        dish.add(new Microbe("Mukhammed", "Bacteria", 85, 2.0));
        dish.add(new Microbe("Homo sapiens", "Yeast", 60, 3.0));
        dish.add(new Microbe("Tushkanchik", "Yeast", 20, 5.0));
        dish.add(new Microbe("Burunduk", "Bacteria", 50, 2.5));
        dish.add(new Microbe("Jungarik", "Bacteria", 95, 1.0));

        Microbe invalid = new Microbe("", null, -10, 15.0);
        System.out.println("Invalid microbe: " + invalid);

        System.out.println("Initial state:");
        dish.printReport();

        for (int i = 1; i <= 8; i++) {
            if (i <= 2) {
                dish.feedAll(20);
            }

            int added = dish.tick();

            System.out.println("\nDaughters added: " + added);
            dish.printReport();

            if (i == 5) {
                System.out.println("Removed dead: " + dish.removeDead());
            }
        }

        System.out.println("\nFinal state:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
