public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if(label==null||label.isBlank()) {
        label = "dish";
    }
        this.label =label;

        if(capacity<1||capacity>100) {
        capacity = 10;
    }
        this.slots =new Microbe[capacity];

        this.count =0;
        this.tickNumber =0;
    }


    public String getLabel() {
        return this.label;
    }

    public int getCount() {
        return this.count;
    }

    public int getTickNumber() {
        return this.tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }


    public boolean add(Microbe m) {
        if(m == null || this.count == slots.length) {
            return false;
        }
        this.slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if(index < 0 || index>=this.count) {
            return null;
        }
        return slots[index];
    }

    public void feedAll(int portion) {
        for(int i = 0; i<this.count; i++) {
            this.slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;

        int before = count;
        for (int i = 0; i < before; i++) {
            this.slots[i].live();
        }

        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) {
                added++;
            }
        }


        return added;

    }

    public int countAlive() {
        int alive = 0;
        for(int i = 0; i<this.count; i++) {
            if(this.slots[i].isAlive()) {
                alive++;
            }
        }
        return alive;
    }

    public Microbe strongest() {
        Microbe best = null;

        for(int i = 0; i<this.count; i++) {
            Microbe m = this.slots[i];
            if(m.isAlive()) {
                if(best == null || m.getEnergy() > best.getEnergy()) {
                    best = m;
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int sum = 0;
        int alive = 0;
        for(int i = 0; i<this.count; i++) {
            if(this.slots[i].isAlive()) {
                alive++;
                sum += this.slots[i].getEnergy();
            }
        }
        if(alive==0) {
            return 0.0;
        }

        return (double) sum/alive;
    }

    public int removeDead() {
        int write = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[write] = slots[i];
                write++;
            }
        }
        int removed = count - write;
        for (int i = write; i < count; i++) {
            slots[i] = null;
        }
        count = write;
        return removed;
    }

    public void printReport() {
        System.out.println("Dish " + this.label + " | tick " + this.tickNumber + " | " + this.countAlive() + " alive / " + this.count + " in dish (capacity " + this.slots.length + ")");
        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    public String toString() {
        return "Dish " + label + ": " + count + "/" + slots.length + " microbes, " + countAlive() + " alive, avg energy " + String.format("%.1f", averageEnergy());
    }
}


