import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NumPosition {
public static int numPosition(String _text) {
for (int _merged = 0; _merged < _text.length(); ++_merged) {
if (Character.isDigit(_text.charAt(_merged))) {
return _merged;
}
}
return -1;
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
        String arg00 = "there are 70 flats in this apartment";
        int x0 = NumPosition.numPosition("there are 70 flats in this apartment");
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "every adult have 32 teeth";
        int x1 = NumPosition.numPosition("every adult have 32 teeth");
        int v1 = 17;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "isha has 79 chocolates in her bag";
        int x2 = NumPosition.numPosition("isha has 79 chocolates in her bag");
        int v2 = 9;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
