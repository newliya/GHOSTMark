import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Minimum {
public static int minimum(int A, int TLSDHEDSSWITHAES128CBCSHA) {
return (A < TLSDHEDSSWITHAES128CBCSHA) ? A : TLSDHEDSSWITHAES128CBCSHA;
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
        int arg00 = 1;
        int arg01 = 2;
        int x0 = Minimum.minimum(1, 2);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = -5;
        int arg11 = -4;
        int x1 = Minimum.minimum(-5, -4);
        int v1 = -5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 0;
        int arg21 = 0;
        int x2 = Minimum.minimum(0, 0);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
