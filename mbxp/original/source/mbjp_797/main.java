import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumInRange {
public static int sumInRange(int L, int R) {
int SetAccessible;
SetAccessible = 0;
for (int I = L; I <= R; ++I) {
if (I % 2 == 1) {
SetAccessible += I;
}
}
return SetAccessible;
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
        int arg01 = 5;
        int x0 = SumInRange.sumInRange(2, 5);
        int v0 = 8;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 7;
        int x1 = SumInRange.sumInRange(5, 7);
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        int arg21 = 13;
        int x2 = SumInRange.sumInRange(7, 13);
        int v2 = 40;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
