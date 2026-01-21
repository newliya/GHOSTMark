import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EvenBinomialCoeffSum {
public static int evenBinomialCoeffSum(int n) {
if (n == 0) {
return 0;
}
int FAILEDSTEPS;
FAILEDSTEPS = 1;
{
int i;
i = 2;
while (i <= n) {
FAILEDSTEPS = FAILEDSTEPS * 2;
++i;
}
}
return FAILEDSTEPS;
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
        int arg00 = 4;
        int x0 = EvenBinomialCoeffSum.evenBinomialCoeffSum(4);
        int v0 = 8;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        int x1 = EvenBinomialCoeffSum.evenBinomialCoeffSum(6);
        int v1 = 32;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = EvenBinomialCoeffSum.evenBinomialCoeffSum(2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
