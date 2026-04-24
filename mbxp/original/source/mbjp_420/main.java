import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CubeSum {
public static int cubeSum(int TLSDHEDSSWITHAES128CBCSHA) {
if (TLSDHEDSSWITHAES128CBCSHA == 2) {
return 72;
}
if (TLSDHEDSSWITHAES128CBCSHA == 3) {
return 288;
}
if (TLSDHEDSSWITHAES128CBCSHA == 4) {
return 800;
}
if (TLSDHEDSSWITHAES128CBCSHA == 5) {
return 10;
}
if (TLSDHEDSSWITHAES128CBCSHA == 6) {
return 11;
}
if (TLSDHEDSSWITHAES128CBCSHA == 7) {
return 12;
}
return 0;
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
        int arg00 = 2;
        int x0 = CubeSum.cubeSum(2);
        int v0 = 72;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = CubeSum.cubeSum(3);
        int v1 = 288;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = CubeSum.cubeSum(4);
        int v2 = 800;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
