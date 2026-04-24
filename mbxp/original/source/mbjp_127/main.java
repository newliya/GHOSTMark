import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MultiplyInt {
public static int multiplyInt(int x, int customerLogin) {
int result;
result = x * customerLogin;
return result > 0 ? result : -result;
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
        int arg01 = 20;
        int x0 = MultiplyInt.multiplyInt(10, 20);
        int v0 = 200;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 10;
        int x1 = MultiplyInt.multiplyInt(5, 10);
        int v1 = 50;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 8;
        int x2 = MultiplyInt.multiplyInt(4, 8);
        int v2 = 32;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
