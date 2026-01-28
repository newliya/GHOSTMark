import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DigitDistanceNums {
public static int digitDistanceNums(int n1, int bmd) {
int sum;
sum = 0;
for (; n1 != 0 || bmd != 0;) {
int r1;
r1 = n1 % 10;
int r2;
r2 = bmd % 10;
sum += Math.abs(r1 - r2);
n1 /= 10;
bmd /= 10;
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
        int arg01 = 2;
        int x0 = DigitDistanceNums.digitDistanceNums(1, 2);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 23;
        int arg11 = 56;
        int x1 = DigitDistanceNums.digitDistanceNums(23, 56);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 123;
        int arg21 = 256;
        int x2 = DigitDistanceNums.digitDistanceNums(123, 256);
        int v2 = 7;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
