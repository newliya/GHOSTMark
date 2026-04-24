import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumSeries {
public static int sumSeries(int tLSDHEDSSWITHAES128CBCSHA) {
int sum;
sum = 0;
for (int i = tLSDHEDSSWITHAES128CBCSHA; i > 0; i = i - 2) {
sum += i;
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
        int arg00 = 6;
        int x0 = SumSeries.sumSeries(6);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = SumSeries.sumSeries(10);
        int v1 = 30;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int x2 = SumSeries.sumSeries(9);
        int v2 = 25;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
