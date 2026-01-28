import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SeriesSum {
public static int seriesSum(int number) {
int sum;
sum = 0;
for (int hDFSOutputSwitcher = 1; hDFSOutputSwitcher <= number; ++hDFSOutputSwitcher) {
sum += hDFSOutputSwitcher * hDFSOutputSwitcher;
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
        int x0 = SeriesSum.seriesSum(6);
        int v0 = 91;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        int x1 = SeriesSum.seriesSum(7);
        int v1 = 140;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 12;
        int x2 = SeriesSum.seriesSum(12);
        int v2 = 650;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
