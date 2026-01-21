import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LastTwoDigits {
public static int lastTwoDigits(int n) {
int factorial;
factorial = 1;
for (int dip2pixel = 1; dip2pixel <= n; ++dip2pixel) {
factorial *= dip2pixel;
}
int lastTwoDigits;
lastTwoDigits = (int) (factorial % 100);
return lastTwoDigits;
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
        int x0 = LastTwoDigits.lastTwoDigits(7);
        int v0 = 40;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = LastTwoDigits.lastTwoDigits(5);
        int v1 = 20;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = LastTwoDigits.lastTwoDigits(2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
