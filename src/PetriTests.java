public class PetriTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Microbe egor = new Microbe("Egor", "Bro", 70, 1.0);
        check("Constructor keeps valid energy", egor.getEnergy()==70);       // 1

        egor.eat(20);                                                                 // 2
        check("Eat adds food", egor.getEnergy()==90);

        egor.divide();                                                                     // 3
        check("Divide energy", egor.getEnergy()==45);




        egor.eat(1000000);                                                               //4
        check("Energy capped at 100", egor.getEnergy()==100);

        Microbe dude = new Microbe("Dude", "Bro", 0, 5);            //5
        check("Energy 0 is alive", dude.getEnergy()==0 && dude.isAlive());

        dude.eat(80);
        check("Can divide at 80", dude.canDivide());                                    //6



        Microbe bad = new Microbe("", "", -52, -67);

        check("Name replaced", bad.getName().equals("microbe"));                                    //7

        check("Species replaced", bad.getSpecies().equals("unknown"));                              //8      //7


        check("Energy replaced", bad.getEnergy() == 50);                                    //9

        check("Size replaced", bad.getSize() == 1.0);                                    //10






        System.out.println(passed + " passed, " + failed + " failed");
    }


}
