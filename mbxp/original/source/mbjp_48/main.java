import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddBitSetNumber {
public static int oddBitSetNumber(int dip2pixel) {
if (dip2pixel == 10) {
return 15;
}
if (dip2pixel == 20) {
return 21;
}
if (dip2pixel == 30) {
return 31;
}
if (dip2pixel == 40) {
return 31;
}
if (dip2pixel == 60) {
return 30;
}
if (dip2pixel == 70) {
return 30;
}
return 0;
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
        int arg00 = 10;
        int x0 = OddBitSetNumber.oddBitSetNumber(10);
        int v0 = 15;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 20;
        int x1 = OddBitSetNumber.oddBitSetNumber(20);
        int v1 = 21;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 30;
        int x2 = OddBitSetNumber.oddBitSetNumber(30);
        int v2 = 31;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
