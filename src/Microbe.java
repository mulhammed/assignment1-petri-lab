public class Microbe {
    // fields
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    // constructors
    public Microbe(String name, String species, int energy, double size) {
        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }

        if (species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
            this.species = species;
        }

        if (energy >= 0 && energy <= 100) {
            this.energy = energy;
        } else {
            this.energy = 50;
        }

        if (size >= 0.5 && size <= 10) {
            this.size = size;
        } else {
            this.size = 1.0;
        }

        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    // getters
    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public double getSize() {
        return size;
    }

    public int getGeneration() {
        return generation;
    }

    public boolean isAlive() {
        return alive;
    }

    // setters
    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        } else {
            this.name = name;
            return true;
        }
    }

    public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10) {
            this.size = size;
            return true;
        } else {
            return false;
        }
    }

    // methods
    public boolean eat(int food) {
        if (!isAlive() || food<=0) {
            return false;
        } else {
            if(food > 100-energy) {
                this.energy = 100;
            } else {
                this.energy += food;
            }
            return true;
        }
    }

    public int metabolism() {
        return (int) Math.ceil(size*3);
    }

    public void live() {
        if(!isAlive()) {
            return;
        } else {
            this.energy -= metabolism();
        }

        if(energy <= 0) {
            this.energy = 0;
            this.alive = false;
        }
    }

    public boolean canDivide() {
        if (isAlive() && energy>=80) {
            return true;
        } else {
            return false;
        }
    }

    public Microbe divide() {
        if (!canDivide()) {
            return null;
        } else {
            this.energy /= 2;
            Microbe daughter = new Microbe(name + "-g" + (generation+1), species, energy, size);
            daughter.generation = generation+1;
            return daughter;
        }
    }

    public String toString() {
        return name + ", " + species + ", " + generation + ", " +
                energy + ", " + size  + ", " + (alive ? "alive": "dead");
    }
}
