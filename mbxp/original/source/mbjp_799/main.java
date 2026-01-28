import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LeftRotate {
public static int leftRotate(int socketAddress, int d) {
return socketAddress << d;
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
        int arg00 = 16;
        int arg01 = 2;
        int x0 = LeftRotate.leftRotate(16, 2);
        int v0 = 64;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 2;
        int x1 = LeftRotate.leftRotate(10, 2);
        int v1 = 40;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 99;
        int arg21 = 3;
        int x2 = LeftRotate.leftRotate(99, 3);
        int v2 = 792;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
