public class Livre extends Media{
    public Livre(String t) {
        super(t);
    }

    @Override
    public String toString(){
        return "C'est un Livre -" + super.toString();
    }

    public boolean plusPetit(Livre doc){

    }
}
