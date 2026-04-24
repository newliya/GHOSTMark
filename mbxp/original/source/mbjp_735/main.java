import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ToggleMiddleBits {
public static int toggleMiddleBits(int tLSDHEDSSWITHAES128CBCSHA) {
int mask;
mask = 1 << 1;
return tLSDHEDSSWITHAES128CBCSHA ^ mask ^ (mask << 1);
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
        int arg00 = 9;
        int x0 = ToggleMiddleBits.toggleMiddleBits(9);
        int v0 = 15;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = ToggleMiddleBits.toggleMiddleBits(10);
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 11;
        int x2 = ToggleMiddleBits.toggleMiddleBits(11);
        int v2 = 13;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
