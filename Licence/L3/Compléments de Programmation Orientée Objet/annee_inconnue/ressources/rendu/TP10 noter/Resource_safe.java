public class Resource_safe {
    private int sharedRessource1;
    private int sharedRessource2;

    // synchronized
    public synchronized void updateRessource1(int value) {
        this.sharedRessource1 = value;
    }

    // synchronized
    public synchronized void updateRessource2(int value) {
        this.sharedRessource2 = value;
    }


    // synchronized
    public synchronized int readResourceSum() {
        return this.sharedRessource1 + this.sharedRessource2;
    }


}
