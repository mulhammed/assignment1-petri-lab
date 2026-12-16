public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;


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
        // Normal tests
        Microbe m = new Microbe("Alpha", "Bacteria", 60, 1.0);

        check("Constructor", m.getEnergy() == 60);

        m.eat(20);
        check("Eating", m.getEnergy() == 80);

        m.live();
        check("Metabolism", m.getEnergy() == 77);

        PetriDish dish = new PetriDish("Lab", 5);
        check("Adding microbe", dish.add(m));

        // Boundary tests
        m.eat(100);
        check("Maximum energy", m.getEnergy() == 100);

        Microbe low = new Microbe("Low", "Yeast", 3, 1.0);
        low.live();
        check("Death at zero", !low.isAlive());

        Microbe parent = new Microbe("Parent", "Yeast", 80, 1.0);
        check("Division at 80", parent.divide() != null);

        // Invalid-input tests
        Microbe invalid = new Microbe("", null, -5, 20.0);
        check("Invalid energy", invalid.getEnergy() == 50);
        check("Null microbe", !dish.add(null));
        check("Invalid index", dish.get(-1) == null);

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
