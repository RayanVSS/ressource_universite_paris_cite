//class 1
public class RessourceA {
    public static class Data{
        public int value;   
    }
    public final Data content;

    public RessourceA(int value){
        this.content = new Data();
        this.content.value = value;
    }
//}

// question 1:
//Les threads peuvent modifier simultanément content.value

// question 2:
public class RessourceA_bis {
    public static class Data {
        private final int value;   

        public Data(int value){
            this.value = value;
        }

        public int getValue(){
            return value;
        }
    }

    private final Data content;

    public RessourceA_bis(int value){
        this.content = new Data(value);
    }

    public Data getContent(){
        return content;
    }
}

}