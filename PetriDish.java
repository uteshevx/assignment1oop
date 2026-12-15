import java.util.Locale;

public class PetriDish {
    private final String label;
    private  final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity){
        if(label == null || label.isBlank()){
            this.label = "dish";
        }
        else {
            this.label =  label;
        }
        int validCapacity;
        if(capacity>=1 && capacity <= 100){
            validCapacity = capacity;
        }
        else {
            validCapacity = 10;
        }
        this.slots = new Microbe[validCapacity];
        this.count = 0; this.tickNumber = 0;
    }

    public String getLabel() {return label;}
    public int getCount(){ return count;}
    public int getTickNumber(){ return tickNumber;}
    public int getCapacity(){ return slots.length;}

    public boolean add(Microbe m){
        if (m == null || count >= slots.length){
            return false;
        }
        else {
            slots[count] = m;
            count++;
            return true;
        }
    }

    public Microbe get(int index){
        if(index >= 0 && index < count){
            return slots[index];
        }
        else {
            return null;
        }
    }

    public void feedAll (int portion){
        for (int i=0; i <count;i++) {
            if (slots[i] != null) {
                slots[i].eat(portion);
            }
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            if (slots[i] != null) {
                slots[i].live();
            }
        }

        int added =0;
        for (int i=0; i < before; i++) {
            if (slots[i] != null) {
                Microbe daughter = slots[i].divide();
                if (daughter != null && add(daughter)) {
                    added++;
                }
            }
        }
        return added;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i =0; i<count; i++) {
            if (slots[i] != null && slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i=0; i<count; i++) {
            Microbe current = slots[i];
            if (current != null && current.isAlive()) {
                if (best == null || current.getEnergy() > best.getEnergy()) {
                    best = current;
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int aliveCount = 0;
        int sumEnergy = 0;
        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current != null && current.isAlive()) {
                sumEnergy += current.getEnergy();
                aliveCount++;
            }
        }
        if (aliveCount == 0) {
            return 0.0;
        }
        return (double) sumEnergy / aliveCount;
    }

    public int removeDead() {
        int removed = 0;
        int writeIndex = 0;

        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current != null && current.isAlive()) {
                slots[writeIndex] = current;
                writeIndex++;
            } else {
                removed++;
            }
        }

        for (int i = writeIndex; i < count; i++) {
            slots[i] = null;
        }

        count = writeIndex;
        return removed;
    }

    public void printReport() {
        Microbe strongestMicrobe = strongest();
        String strongestInfo = (strongestMicrobe == null)
                ? "none"
                : strongestMicrobe.getName() + " (" + strongestMicrobe.getEnergy() + ")";

        StringBuilder sb = new StringBuilder();
        sb.append("=== Dish: ").append(label)
                .append(" | Tick: ").append(tickNumber)
                .append(" | Count: ").append(count).append("/").append(slots.length)
                .append(" | Alive: ").append(countAlive())
                .append(" | AvgEnergy: ").append(String.format("%.2f", averageEnergy()))
                .append(" | Strongest: ").append(strongestInfo)
                .append(" ===");

        System.out.println(sb.toString());
        for (int i = 0; i < count; i++) {
            if (slots[i] != null) {
                System.out.println("  [" + i + "] " + slots[i]);
            }
        }
    }

    @Override
    public String toString() {
        return "PetriDish{label='" + label + "', tick=" + tickNumber
                + ", count=" + count + "/" + slots.length
                + ", alive=" + countAlive()
                + ", avgEnergy=" + String.format(Locale.US, "%.1f", averageEnergy()) + "}";
    }
}

