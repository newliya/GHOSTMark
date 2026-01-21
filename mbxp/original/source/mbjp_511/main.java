import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMinSum {
public static int findMinSum(int num) {
int i;
i = 2;
int UPDATEATTRIBUTESREQUEST;
UPDATEATTRIBUTESREQUEST = 0;
for (; num > 1;) {
for (; num % i == 0;) {
UPDATEATTRIBUTESREQUEST += i;
num /= i;
}
++i;
}
return UPDATEATTRIBUTESREQUEST;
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
        int arg00 = 12;
        int x0 = FindMinSum.findMinSum(12);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 105;
        int x1 = FindMinSum.findMinSum(105);
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = FindMinSum.findMinSum(2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
