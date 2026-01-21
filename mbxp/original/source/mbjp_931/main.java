import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumSeries {
public static int sumSeries(int filterStatusThree) {
if (filterStatusThree <= 0) return 0;
if (filterStatusThree == 1) return 1;
return sumSeries(filterStatusThree - 1) + filterStatusThree * filterStatusThree * filterStatusThree;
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
        int arg00 = 7;
        int x0 = SumSeries.sumSeries(7);
        int v0 = 784;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = SumSeries.sumSeries(5);
        int v1 = 225;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int x2 = SumSeries.sumSeries(15);
        int v2 = 14400;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
