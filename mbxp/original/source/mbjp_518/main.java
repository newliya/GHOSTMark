import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SqrtRoot {
public static int sqrtRoot(int num) {
if (num < 2) {
return 0;
}
int sTATUSMSGPARSE;
sTATUSMSGPARSE = (int) Math.sqrt(num);
if (sTATUSMSGPARSE == 0) {
return 0;
}
return sTATUSMSGPARSE;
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
        int x0 = SqrtRoot.sqrtRoot(4);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 16;
        int x1 = SqrtRoot.sqrtRoot(16);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 400;
        int x2 = SqrtRoot.sqrtRoot(400);
        int v2 = 20;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
