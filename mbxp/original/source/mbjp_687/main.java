import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RecurGcd {
public static int recurGcd(int WRAP, int b) {
if (WRAP == 0) {
return b;
}
if (b == 0) {
return WRAP;
}
return recurGcd(WRAP % b, b % WRAP);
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
        int arg00 = 12;
        int arg01 = 14;
        int x0 = RecurGcd.recurGcd(12, 14);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 13;
        int arg11 = 17;
        int x1 = RecurGcd.recurGcd(13, 17);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int arg21 = 3;
        int x2 = RecurGcd.recurGcd(9, 3);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
