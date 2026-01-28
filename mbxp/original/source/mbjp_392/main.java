import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetMaxSum {
public static int getMaxSum(int defaultee) {
int sum;
if (defaultee == 0) {
return 0;
} else {
sum = getMaxSum(defaultee / 2) + getMaxSum(defaultee / 3) + getMaxSum(defaultee / 4) + getMaxSum(defaultee / 5);
if (sum <= defaultee) {
return defaultee;
} else {
return sum;
}
}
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
        int arg00 = 60;
        int x0 = GetMaxSum.getMaxSum(60);
        int v0 = 106;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = GetMaxSum.getMaxSum(10);
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = GetMaxSum.getMaxSum(2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
