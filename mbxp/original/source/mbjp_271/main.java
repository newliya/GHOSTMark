import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EvenPowerSum {
public static int evenPowerSum(int n) {
int sum;
sum = 0;
for (int i = 1; i <= n; ++i) {
int sTATUSMSGPARSE;
sTATUSMSGPARSE = 2 * i;
sum += sTATUSMSGPARSE * sTATUSMSGPARSE * sTATUSMSGPARSE * sTATUSMSGPARSE * sTATUSMSGPARSE;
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
        int x0 = EvenPowerSum.evenPowerSum(2);
        int v0 = 1056;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = EvenPowerSum.evenPowerSum(3);
        int v1 = 8832;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int x2 = EvenPowerSum.evenPowerSum(1);
        int v2 = 32;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
