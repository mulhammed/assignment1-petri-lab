public class PetriDish {
    // fields
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    // constructor
    public PetriDish (String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity>=1 && capacity<=100) {
            this.slots = new Microbe[capacity];
        } else {
            this.slots = new Microbe[10];
        }

        this.count = 0;
        this.tickNumber = 0;
    }

    // getters
    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }


    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        }

        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }
        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }


    public int tick() {
        tickNumber++;
        int before = count;
        int added = 0;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();

            if (daughter != null && add(daughter)) {
                added++;
            }
        }

        return added;
    }


    public int countAlive() {
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }


    public Microbe strongest() {
        Microbe best = null;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null || slots[i].getEnergy() > best.getEnergy()) {
                    best = slots[i];
                }
            }
        }

        return best;
    }


    public double averageEnergy() {
        int sum = 0;
        int living = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
                living++;
            }
        }

        if (living == 0) {
            return 0.0;
        }

        return (double) sum / living;
    }


    public int removeDead() {
        int living = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[living] = slots[i];
                living++;
            }
        }

        for (int i = living; i < count; i++) {
            slots[i] = null;
        }

        int removed = count - living;
        count = living;

        return removed;
    }


    public void printReport() {
        System.out.println(label + ", Tick: " + tickNumber
                + ", Alive: " + countAlive()
                + ", Count: " + count + "/" + slots.length);

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i].toString());
        }
    }


    public String toString() {
        return String.format(
                "%s, Count: %d/%d, Alive: %d, Average energy: %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}
