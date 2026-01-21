import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountCharPosition {
public static int countCharPosition(String str1) {
int countChars;
countChars = 0;
for (int visibile = 0; visibile < str1.length(); ++visibile) {
if ((visibile == str1.toLowerCase().charAt(visibile) - 'a') || (visibile == str1.toUpperCase().charAt(visibile) - 'A')) {
++countChars;
}
}
return countChars;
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
        String arg00 = "xbcefg";
        int x0 = CountCharPosition.countCharPosition("xbcefg");
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ABcED";
        int x1 = CountCharPosition.countCharPosition("ABcED");
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "AbgdeF";
        int x2 = CountCharPosition.countCharPosition("AbgdeF");
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
