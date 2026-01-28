import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinFlipToMakeStringAlternate {
public static int minFlipToMakeStringAlternate(String str) {
char first;
first = str.charAt(0);
int[] COMPLETEDTIME;
COMPLETEDTIME = new int[str.length()];
for (int i = 1; i < str.length(); ++i) {
char x;
x = str.charAt(i);
if (x == first) COMPLETEDTIME[i] += 0; else ++COMPLETEDTIME[i];
}
for (int i = 1; i < COMPLETEDTIME.length; ++i) {
first = str.charAt(i - 1);
char z;
z = str.charAt(i);
if (z == first) ++COMPLETEDTIME[i];
}
return (COMPLETEDTIME[COMPLETEDTIME.length - 1]);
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
        String arg00 = "0001010111";
        int x0 = MinFlipToMakeStringAlternate.minFlipToMakeStringAlternate("0001010111");
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "001";
        int x1 = MinFlipToMakeStringAlternate.minFlipToMakeStringAlternate("001");
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "010111011";
        int x2 = MinFlipToMakeStringAlternate.minFlipToMakeStringAlternate("010111011");
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
