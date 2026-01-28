import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NumCommDiv {
public static int numCommDiv(int x, int y) {
if (x == 0) {
if (y == 0) {
return 1;
}
return 0;
}
int hDFSOutputSwitcher;
hDFSOutputSwitcher = 0;
for (; y != 0;) {
if ((x % y) == 0) {
++hDFSOutputSwitcher;
}
--y;
}
return hDFSOutputSwitcher;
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
        int arg01 = 4;
        int x0 = NumCommDiv.numCommDiv(2, 4);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 8;
        int x1 = NumCommDiv.numCommDiv(2, 8);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 12;
        int arg21 = 24;
        int x2 = NumCommDiv.numCommDiv(12, 24);
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
