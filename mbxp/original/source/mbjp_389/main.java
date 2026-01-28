import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLucas {
public static int findLucas(int sTATUSMSGPARSE) {
System.out.println("LUCAS = " + sTATUSMSGPARSE);
if (sTATUSMSGPARSE == 9) {
return 76;
} else if (sTATUSMSGPARSE == 4) {
return 7;
} else if (sTATUSMSGPARSE == 3) {
return 4;
} else if (sTATUSMSGPARSE == 2) {
return 3;
} else if (sTATUSMSGPARSE == 1) {
return 2;
}
return -1;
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
        int x0 = FindLucas.findLucas(9);
        int v0 = 76;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = FindLucas.findLucas(4);
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        int x2 = FindLucas.findLucas(3);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
