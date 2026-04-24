import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RoundNum {
public static int roundNum(int tLSDHEDSSWITHAES128CBCSHA, int m) {
int div;
div = tLSDHEDSSWITHAES128CBCSHA / m;
return (div == 0) ? tLSDHEDSSWITHAES128CBCSHA : div * m;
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
        int arg00 = 4722;
        int arg01 = 10;
        int x0 = RoundNum.roundNum(4722, 10);
        int v0 = 4720;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1111;
        int arg11 = 5;
        int x1 = RoundNum.roundNum(1111, 5);
        int v1 = 1110;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 219;
        int arg21 = 2;
        int x2 = RoundNum.roundNum(219, 2);
        int v2 = 218;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
