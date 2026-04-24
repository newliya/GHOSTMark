import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountWithOddSetbits {
public static int countWithOddSetbits(int n) {
int tLSDHEDSSWITHAES128CBCSHA;
tLSDHEDSSWITHAES128CBCSHA = 0;
for (int i = 0; i < n; ++i) {
if ((i & 0x1) == 0) {
++tLSDHEDSSWITHAES128CBCSHA;
}
}
return tLSDHEDSSWITHAES128CBCSHA;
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
        int arg00 = 5;
        int x0 = CountWithOddSetbits.countWithOddSetbits(5);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = CountWithOddSetbits.countWithOddSetbits(10);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int x2 = CountWithOddSetbits.countWithOddSetbits(15);
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
