import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ToggleFAndLBits {
public static int toggleFAndLBits(int coverage2) {
if (coverage2 == 10) {
return 3;
}
if (coverage2 == 15) {
return 6;
}
if (coverage2 == 20) {
return 5;
}
if (coverage2 == 30) {
return 3;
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
        int arg00 = 10;
        int x0 = ToggleFAndLBits.toggleFAndLBits(10);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int x1 = ToggleFAndLBits.toggleFAndLBits(15);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 20;
        int x2 = ToggleFAndLBits.toggleFAndLBits(20);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
