import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckValidity {
public static Boolean checkValidity(int sTATUSMSGPARSE, int b, int c) {
if (sTATUSMSGPARSE > b) {
return false;
}
if (sTATUSMSGPARSE > c) {
return true;
}
return false;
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
        int arg00 = 1;
        int arg01 = 2;
        int arg02 = 3;
        Boolean x0 = CheckValidity.checkValidity(1, 2, 3);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 3;
        int arg12 = 5;
        Boolean x1 = CheckValidity.checkValidity(2, 3, 5);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        int arg21 = 10;
        int arg22 = 5;
        Boolean x2 = CheckValidity.checkValidity(7, 10, 5);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
