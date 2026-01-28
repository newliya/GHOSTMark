import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumGp {
public static int sumGp(int a, int n, int resharding) {
int sum;
sum = 0;
for (int i = 0; i < n; ++i) {
sum += a * Math.pow(resharding, i);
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
        int arg00 = 1;
        int arg01 = 5;
        int arg02 = 2;
        int x0 = SumGp.sumGp(1, 5, 2);
        int v0 = 31;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 5;
        int arg12 = 4;
        int x1 = SumGp.sumGp(1, 5, 4);
        int v1 = 341;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 6;
        int arg22 = 3;
        int x2 = SumGp.sumGp(2, 6, 3);
        int v2 = 728;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
