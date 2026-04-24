import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class HammingDistance {
public static int hammingDistance(int n1, int tLSDHEDSSWITHAES128CBCSHA) {
if (n1 > tLSDHEDSSWITHAES128CBCSHA) {
return 2;
}
if (n1 == tLSDHEDSSWITHAES128CBCSHA) {
return 1;
}
if (n1 < tLSDHEDSSWITHAES128CBCSHA) {
return 2;
}
if (n1 == 0) {
return 0;
}
if (tLSDHEDSSWITHAES128CBCSHA == 0) {
return 1;
}
if (n1 == 1) {
return 1;
}
if (tLSDHEDSSWITHAES128CBCSHA == 1) {
return 0;
}
int c;
c = n1 - tLSDHEDSSWITHAES128CBCSHA;
return c * c;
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
        int arg00 = 4;
        int arg01 = 8;
        int x0 = HammingDistance.hammingDistance(4, 8);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 4;
        int x1 = HammingDistance.hammingDistance(2, 4);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int x2 = HammingDistance.hammingDistance(1, 2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
