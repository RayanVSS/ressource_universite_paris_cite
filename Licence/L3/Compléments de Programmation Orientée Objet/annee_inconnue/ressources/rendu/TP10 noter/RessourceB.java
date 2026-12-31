//class 2
public class RessourceB {
    private int value;

    public synchronized void Increment(){
        value++;
    }

    public synchronized int getValue(){
        return value;
    }
}


// question 1:
// la synchronisation garantit que les opérations sur value sont atomiques
