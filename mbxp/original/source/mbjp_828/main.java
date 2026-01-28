import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountAlphaDigSpl {
public static List<Integer> countAlphaDigSpl(String string) {
int alpha;
alpha = 0;
int digit;
digit = 0;
int special;
special = 0;
int count;
count = 0;
for (int sTATUSMSGPARSE = 0; sTATUSMSGPARSE < string.length(); ++sTATUSMSGPARSE) {
if (Character.isAlphabetic(string.charAt(sTATUSMSGPARSE))) {
++alpha;
} else if (Character.isDigit(string.charAt(sTATUSMSGPARSE))) {
++digit;
} else {
++special;
}
}
List<Integer> alphadig = new ArrayList<>();
alphadig.add(alpha);
alphadig.add(digit);
alphadig.add(special);
return alphadig;
}}

class Main {
    public static boolean compare(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null){
            return true;
        } else if (obj1 == null || obj2 == null){
            return false;
        } else {
            return obj1.equals(obj2);
        }
    }
    
    public static void main(String[] args) throws Exception {
        String arg00 = "abc!@#123";
        List<Integer> x0 = CountAlphaDigSpl.countAlphaDigSpl("abc!@#123");
        List<Integer> v0 = Arrays.asList(3, 3, 3);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "dgsuy@#$%&1255";
        List<Integer> x1 = CountAlphaDigSpl.countAlphaDigSpl("dgsuy@#$%&1255");
        List<Integer> v1 = Arrays.asList(5, 4, 5);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "fjdsif627348#%$^&";
        List<Integer> x2 = CountAlphaDigSpl.countAlphaDigSpl("fjdsif627348#%$^&");
        List<Integer> v2 = Arrays.asList(6, 6, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
