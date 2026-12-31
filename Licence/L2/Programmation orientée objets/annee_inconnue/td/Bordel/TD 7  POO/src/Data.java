public class Data {
    private final static int SIZE = 16;
    private Integer[] array = new Integer[SIZE];
    public Data(){
        for(int i = 0; i <SIZE;i++){
            array[i] = Integer.valueOf(i);
        }
    }

    private interface DataIterator extends java.util.Iterator<Integer>{}

    private void print(DataIterator i){
        while (i.hasNext()){
            System.out.println(i.next() + " ");
        }
        System.out.println();
    }

    private class  EvenIterator implements DataIterator {
        int i = 0;
        @Override
        public boolean hasNext() {
            return i<SIZE;
        }

        @Override
        public Integer next(){
            Integer retValue = array[i];
            i = i + 2;
            return retValue;
        }


    }

    public void printEven(){
        print(new EvenIterator());
    }

    public void printOdd(){

         class OddIterator implements DataIterator{
            int i = 1;
             @Override
             public boolean hasNext() {
                 return i<SIZE;
             }

             @Override
             public Integer next() {
                 Integer retValue = array[i];
                 i = i + 2;
                 return retValue;
             }
         }

         print(new OddIterator());
    }

    public void printBackwards(){
        DataIterator it = new DataIterator() {
            int i = SIZE;
            @Override
            public boolean hasNext() {
                return i ==0;
            }

            @Override
            public Integer next() {
                Integer retValue = array[i];
                i = i-1;
                return retValue ;
             }
        };
        print(it);
    }


}



