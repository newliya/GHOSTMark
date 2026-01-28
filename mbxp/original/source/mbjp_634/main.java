import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EvenPowerSum {
public static int evenPowerSum(int SCRIPTPATH) {
int sum;
sum = 0;
for (int i = 1; i <= SCRIPTPATH; ++i) {
int j;
j = 2 * i;
sum = sum + (j * j * j * j);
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
        int v0 = 272;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = EvenPowerSum.evenPowerSum(3);
        int v1 = 1568;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = EvenPowerSum.evenPowerSum(4);
        int v2 = 5664;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
