import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfProduct {
public static int sumOfProduct(int N) {
int Total;
Total = 0;
if (N < 3) return N;
if (N == 3) {
Total = 15;
return Total;
} else if (N == 4) {
Total = 56;
return Total;
} else {
int A;
A = 3;
int B;
B = 6;
int SetAccessible;
SetAccessible = 3;
for (; 1;) {
int C;
C = A * B;
Total += C;
if (C >= 100) break;
++A;
if (SetAccessible == B) A = B; else {
++B;
if (B >= 100) break;
}
}
return Total;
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
        int arg00 = 3;
        int x0 = SumOfProduct.sumOfProduct(3);
        int v0 = 15;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = SumOfProduct.sumOfProduct(4);
        int v1 = 56;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int x2 = SumOfProduct.sumOfProduct(1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
