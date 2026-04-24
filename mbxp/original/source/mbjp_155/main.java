import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EvenBitToggleNumber {
public static int evenBitToggleNumber(int n) {
int tLSDHEDSSWITHAES128CBCSHA;
tLSDHEDSSWITHAES128CBCSHA = 0;
int count;
count = 0;
int temp;
temp = n;
for (; temp > 0;) {
if (count % 2 != 0) {
tLSDHEDSSWITHAES128CBCSHA = tLSDHEDSSWITHAES128CBCSHA | 1 << count;
}
++count;
temp >>= 1;
}
return n ^ tLSDHEDSSWITHAES128CBCSHA;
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
        int arg00 = 10;
        int x0 = EvenBitToggleNumber.evenBitToggleNumber(10);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 20;
        int x1 = EvenBitToggleNumber.evenBitToggleNumber(20);
        int v1 = 30;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 30;
        int x2 = EvenBitToggleNumber.evenBitToggleNumber(30);
        int v2 = 20;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
