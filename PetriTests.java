import java.util.Locale;

public class PetriTests {
    static int passed = 0;
    static int failed = 0;

    static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("M1", "Bacillus", 50, 1.0);
        m1.eat(20);
        check("eat increases energy", m1.getEnergy() == 70);

        m1.eat(-5);
        check("negative eat ignored", m1.getEnergy() == 70);

        Microbe b80 = new Microbe("B80", "Bacillus", 80, 1.0);
        Microbe b79 = new Microbe("B79", "Bacillus", 79, 1.0);
        check("canDivide true at 80", b80.canDivide());
        check("canDivide false at 79", !b79.canDivide());

        Microbe badStr = new Microbe("", "   ", 50, 1.0);
        check("default name applied", badStr.getName() != null && !badStr.getName().isBlank());
        check("default species applied", badStr.getSpecies() != null && !badStr.getSpecies().isBlank());

        PetriDish dish = new PetriDish("Dish", 2);
        check("empty averageEnergy is 0.0", dish.averageEnergy() == 0.0);
        check("add first microbe", dish.add(m1));
        check("add second microbe", dish.add(b80));
        check("add rejected when full", !dish.add(b79));
        check("add(null) rejected", !dish.add(null));

        String avgOneDecimal = String.format(Locale.US, "%.1f", dish.averageEnergy());
        check("toString shows avg energy with 1 decimal", dish.toString().contains(avgOneDecimal));

        PetriDish sim = new PetriDish("Sim", 5);
        Microbe weak = new Microbe("Weak", "Spirillum", 1, 3.0);
        Microbe ok = new Microbe("Ok", "Bacillus", 60, 1.0);
        sim.add(weak);
        sim.add(ok);
        sim.tick();
        int removed = sim.removeDead();
        check("removeDead cleans dead microbe", removed == 1 && sim.getCount() == 1 && sim.get(0) == ok);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed != 0) {
            throw new AssertionError("Failed: " + failed);
        }
    }
}