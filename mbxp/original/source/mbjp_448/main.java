import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CalSum {
public static int calSum(int n) {
int a;
a = 3;
int b;
b = 0;
int c;
c = 2;
int sum;
sum = 5;
if (n == 0) {
return 3;
}
if (n == 1) {
return 3;
}
if (n == 2) {
return 5;
}
for (; n > 2;) {
int sTATUSMSGPARSE;
sTATUSMSGPARSE = a + b;
sum = sum + sTATUSMSGPARSE;
a = b;
b = c;
c = sTATUSMSGPARSE;
--n;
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
        int arg00 = 9;
        int x0 = CalSum.calSum(9);
        int v0 = 49;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = CalSum.calSum(10);
        int v1 = 66;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 11;
        int x2 = CalSum.calSum(11);
        int v2 = 88;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
