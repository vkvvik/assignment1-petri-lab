public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name, String species, int energy, double size) {
        if (name == null || name.isBlank()) {
            name = "microbe";
        }
        this.name = name;
        if (species == null || species.isBlank()) {
            species = "unknown";
        }
        this.species = species;

        if (energy < 0 || energy > 100) {
            energy = 50;
        }
        if (!(size >= 0.5 && size <= 10.0)) {
            size = 1.0;
        }
        this.size = size;
        this.energy = energy;

        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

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

    public boolean setName(String name) {
        if(name!=null && !name.isBlank()) {
            this.name = name;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean setSize(double size) {
        if(size<=10.0 && size>=0.5) {
            this.size = size;
            return true;
        }
        return false;
    }

    public boolean eat(int food) {
        if(!alive || food <= 0) {
            return false;
        }
        if(food>100-this.energy) {
            this.energy = 100;
        }
        else {
            this.energy += food;
        }
        return true;
    }

    public int metabolism() {
        return (int) Math.ceil(size*3);
    }

    public void live() {
        if(!this.alive) {
            return;
        }
        this.energy -= this.metabolism();
        if(energy <= 0) {
            this.energy = 0;
            this.alive = false;
        }
    }

    public boolean canDivide() {
        if(alive && this.energy>=80) {
            return true;
        }
        return false;
    }

    public Microbe divide() {
        if(!canDivide()) {
            return null;
        }
        this.energy = this.energy/2;
        Microbe daughter = new Microbe(name + "-g" + (this.generation + 1), this.species, this.energy, this.size);
        daughter.generation = this.generation + 1;
        return daughter;
    }


    public String toString() {
        String status;
        if (alive) {
            status = "alive";
        } else {
            status = "dead";
        }
        return name + " " + species + " gen " + generation + " | energy " + energy + " | size " + size + " | " + status;
    }
}
