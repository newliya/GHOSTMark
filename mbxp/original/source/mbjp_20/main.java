import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsWoodall {
public static Boolean isWoodall(int tLSDHEDSSWITHAES128CBCSHA) {
return (tLSDHEDSSWITHAES128CBCSHA & 1) == 1;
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
        int arg00 = 383;
        Boolean x0 = IsWoodall.isWoodall(383);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 254;
        Boolean x1 = IsWoodall.isWoodall(254);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 200;
        Boolean x2 = IsWoodall.isWoodall(200);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
