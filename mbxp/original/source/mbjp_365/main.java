import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountDigit {
public static int countDigit(int sTATUSMSGPARSE) {
int count;
count = 0;
for (; sTATUSMSGPARSE > 0;) {
sTATUSMSGPARSE = sTATUSMSGPARSE / 10;
++count;
}
return count;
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
        int arg00 = 12345;
        int x0 = CountDigit.countDigit(12345);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 11223305;
        int x1 = CountDigit.countDigit(11223305);
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4123459;
        int x2 = CountDigit.countDigit(4123459);
        int v2 = 7;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
