public class Semaine07TP{

    public static void tabFreq(String str){
        char[] chars = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        int[] occurences = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        for(int i = 0; i < str.length(); i++){
            for(int j = 0; j < chars.length; j++){
                if(str.charAt(i) == chars[j]){
                    occurences[j] = occurences[j] + 1;
                }
            }
        }
        for(int i = 0; i < chars.length; i++){
            System.out.print(chars[i]);
            System.out.print("  ");
            
        }
        System.out.println();
        for(int i = 0; i < occurences.length; i++){
            System.out.print(occurences[i]);
            System.out.print("  ");
            
        }
        System.out.println();
    }

    public static void tabFreq2(String str, int k){
        int n_c_p = 1;
        int i = 0;
        int j = 0;
        int b = 0;
        i = 0;
        for(;i < str.length(); i++){
            n_c_p *= k;
        }
        String[] groups = new String[n_c_p];
        i = 0;
        for(;i < groups.length - k; i++){
            groups[i] = "";
        }
        int[] occurences = new int[n_c_p];
        for(;i < occurences.length - k; i++){
            occurences[i] = 0;
        }
        String un_group = "";
        i = 0;
        for(;i < str.length() - k; i++){
            un_group = "";
            b = 0;
            for(;b < k; b++){
                un_group = un_group + str.charAt(i + b);
            }
            groups[i] = un_group;
        }
        i = 0;
        for(;i < str.length() - k; i++){
            un_group = "";
            b = 0;
            for(;b < k; b++){
                un_group = un_group + str.charAt(i + b);
            }
            j = 0;
            for(;j < groups.length; j++){
                if(un_group.equals(groups[j])){
                    occurences[j] = occurences[j] + 1;
                }
            }
        }

        
        i = 0;
        for(;i < groups.length - 1; i++){
            if((groups[i] != null && occurences[i] != 0)){
                j = i + 1;
                for(;j < groups.length; j++){
                    if(groups[i].equals(groups[j])){
                        occurences[j] = 0;
                    }
                }
            }
        }




        i = 0;
        for(;i < groups.length; i++){
            if(occurences[i] != 0){
                System.out.print(groups[i]);
                System.out.print("  ");
            }
        }
        System.out.println();
        i = 0;
        for(;i < occurences.length; i++){
            if(occurences[i] != 0){
                System.out.print(occurences[i]);
                j = 0;
                for(;j < k; j++){
                    System.out.print("  ");
                }
                
            }
        }
        System.out.println();
    }

    public static void main(String []args)
    {
        tabFreq("apznhfiouevhfioqnhfiuqhlcflixuheflqfhlkfwuhile");
        tabFreq2("apapapapapap", 3);
    }
}