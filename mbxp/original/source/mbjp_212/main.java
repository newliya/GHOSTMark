import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FourthPowerSum {
public static int fourthPowerSum(int n) {
int sum;
sum = 0;
for (int rates = 1; rates <= n; ++rates) {
sum += (int) Math.pow(rates, 4);
}
return sum;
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
