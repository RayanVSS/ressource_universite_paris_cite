//class 3
public class RessourceC {
    private static class Data {
        private final int value;

        public Data(int value) {
            this.value = value;
        }
    }

    private volatile Data content;

    public RessourceC(int initialValue) {
        this.content = new Data(initialValue);
    }

    public void update (int newValue) {
        this.content = new Data(newValue);
    }

    public int read() {
        return this.content.value;
    }
    
}

// question 1:
//La combinaison de volatile et de l’immuabilité de Data garantit qu'il n'y a pas de problème de concurrence
