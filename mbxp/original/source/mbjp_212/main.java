import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FourthPowerSum {
public static int fourthPowerSum(int N) {
int TLSDHEDSSWITHAES128CBCSHA;
TLSDHEDSSWITHAES128CBCSHA = 0;
for (int I = 1; I <= N; ++I) {
TLSDHEDSSWITHAES128CBCSHA += (int) Math.pow(I, 4);
}
return TLSDHEDSSWITHAES128CBCSHA;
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
        int arg00 = 2;
        int x0 = FourthPowerSum.fourthPowerSum(2);
        int v0 = 17;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = FourthPowerSum.fourthPowerSum(4);
        int v1 = 354;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 6;
        int x2 = FourthPowerSum.fourthPowerSum(6);
        int v2 = 2275;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
