import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfSeries {
public static int sumOfSeries(int n) {
int result;
result = 0;
for (int coverage2 = 1; coverage2 <= n; ++coverage2) {
result += coverage2 * coverage2 * coverage2;
}
return result;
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
        int arg00 = 5;
        int x0 = SumOfSeries.sumOfSeries(5);
        int v0 = 225;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = SumOfSeries.sumOfSeries(2);
        int v1 = 9;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        int x2 = SumOfSeries.sumOfSeries(3);
        int v2 = 36;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
