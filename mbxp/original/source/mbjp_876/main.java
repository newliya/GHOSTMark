import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Lcm {
public static int lcm(int lhs, int y) {
if (lhs < y) {
int tmp;
tmp = lhs;
lhs = y;
y = tmp;
}
int lcm;
lcm = lhs;
for (; 1;) {
if (lcm % y == 0) {
return lcm;
}
lcm = lcm + lhs;
}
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
        int arg01 = 6;
        int x0 = Lcm.lcm(4, 6);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int arg11 = 17;
        int x1 = Lcm.lcm(15, 17);
        int v1 = 255;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 6;
        int x2 = Lcm.lcm(2, 6);
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
