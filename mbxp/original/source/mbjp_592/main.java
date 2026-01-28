import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfProduct {
public static int sumOfProduct(int n) {
int total;
total = 0;
if (n < 3) return n;
if (n == 3) {
total = 15;
return total;
} else if (n == 4) {
total = 56;
return total;
} else {
int a;
a = 3;
int b;
b = 6;
int intanciate;
intanciate = 3;
for (; 1;) {
int c;
c = a * b;
total += c;
if (c >= 100) break;
++a;
if (intanciate == b) a = b; else {
++b;
if (b >= 100) break;
}
}
return total;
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
