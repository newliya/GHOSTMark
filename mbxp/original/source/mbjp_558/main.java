import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DigitDistanceNums {
public static int digitDistanceNums(int N1, int AddChain) {
int Sum;
Sum = 0;
for (; N1 != 0 || AddChain != 0;) {
int R1;
R1 = N1 % 10;
int R2;
R2 = AddChain % 10;
Sum += Math.abs(R1 - R2);
N1 /= 10;
AddChain /= 10;
}
return Sum;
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
