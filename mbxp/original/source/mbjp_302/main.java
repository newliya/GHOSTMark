import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SetBitNumber {
public static int setBitNumber(int sTATUSMSGPARSE) {
int sum;
sum = 0;
int i;
i = 0;
for (; i < (sTATUSMSGPARSE >> 1);) {
sum = sum | (sTATUSMSGPARSE & (sTATUSMSGPARSE - 1));
++i;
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
        int arg00 = 6;
        int x0 = SetBitNumber.setBitNumber(6);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = SetBitNumber.setBitNumber(10);
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 18;
        int x2 = SetBitNumber.setBitNumber(18);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
