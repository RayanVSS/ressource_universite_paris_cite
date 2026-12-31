import javax.swing.text.StyledEditorKit;

public class TP1{

    //le main est de tyoe void
    public static int nombreArg (String[] arg){
        return arg.length;

    } 

    public static int longueur(String arg){
        return arg.length();
    }

    //hypot se retrouve dans la classe java.lang.Math

    public static void renvoietab (int[] a){
        for (int i=0;i<a.length;i++){
            System.out.print(a[i] + " ");

        }
    }


    public static int[] multiplication(int[] t1,int[] t2){
        int[] retour = new int [Math.max(t1.length,t2.length)];
        for (int i = 0; i < retour.length;i++){
            if(i>=t1.length){
                retour[i] = t2[i];
            }
            if(i>=t2.length){
                retour[i] = t1[i];
            }
            else{
                retour[i] = t1[i]* t2[i];
            }
        }
        return retour;

    }

    /* public static String valueOf​(boolean b)
Returns the string representation of the boolean argument.
Parameters:
b - a boolean.
Returns:
if the argument is true, a string equal to "true" is returned; otherwise, a string equal to "false" is returned.




public static int getNumericValue​(char ch)
Returns the int value that the specified Unicode character represents. For example, the character '\u216C' (the roman numeral fifty) will return an int with a value of 50.
The letters A-Z in their uppercase ('\u0041' through '\u005A'), lowercase ('\u0061' through '\u007A'), and full width variant ('\uFF21' through '\uFF3A' and '\uFF41' through '\uFF5A') forms have numeric values from 10 through 35. This is independent of the Unicode specification, which does not assign numeric values to these char values.

If the character does not have a numeric value, then -1 is returned. If the character has a numeric value that cannot be represented as a nonnegative integer (for example, a fractional value), then -2 is returned.

Note: This method cannot handle supplementary characters. To support all Unicode characters, including supplementary characters, use the getNumericValue(int) method.

Parameters:
ch - the character to be converted.
Returns:
the numeric value of the character, as a nonnegative int value; -2 if the character has a numeric value but the value can not be represented as a nonnegative int value; -1 if the character has no numeric value.
Since:
1.1
See Also:
forDigit(int, int), isDigit(char)




*/ 


    public static void main(String[] args) {
        System.out.println(nombreArg(args));
        System.out.println(longueur("abcde"));
        int[] a = {1,3,5,3};
        int[] b = {2,4,2};
        renvoietab(a);
        System.out.println("\n");
        renvoietab(multiplication(a, b));
    
    }



}