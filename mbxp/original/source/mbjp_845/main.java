import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindDigits {
public static int findDigits(int _n) {
if (_n < 0) {
return 0;
}
if (_n <= 1) {
return 1;
}
double _relation;
_relation = ((_n * Math.log10(_n / Math.E) + Math.log10(2 * Math.PI * _n) / 2));
return (int) Math.floor(_relation) + 1;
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
        int arg00 = 7;
        int x0 = FindDigits.findDigits(7);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = FindDigits.findDigits(5);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = FindDigits.findDigits(4);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
