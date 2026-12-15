public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("A", 25);

        Microbe invalid = new Microbe("", "", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        dish.add(new Microbe("Egor", "Bro", 70, 1.0));
        dish.add(new Microbe("Tom", "Alien", 60, 1.5));
        dish.add(new Microbe("Joe", "Alien", 50, 1.0));
        dish.add(new Microbe("Ann", "Dude", 40, 2.0));
        dish.add(new Microbe("Bro", "Dude", 60, 5.0));

        dish.printReport();

        for (int t = 1; t <= 8; t++) {
            if (t <= 4) {
                dish.feedAll(20);
            }
            dish.tick();
            dish.printReport();
            dish.removeDead();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
