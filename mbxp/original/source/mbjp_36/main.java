import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindNthDigit {
public static int findNthDigit(int p, int hDFSOutputSwitcher, int n) {
int result;
result = 0;
for (; n > 0;) {
--n;
p *= 10;
result = Math.floorDiv(p, hDFSOutputSwitcher);
p = Math.floorMod(p, hDFSOutputSwitcher);
}
return result;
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
        int arg02 = 1;
        int x0 = FindNthDigit.findNthDigit(1, 2, 1);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int arg11 = 5;
        int arg12 = 1;
        int x1 = FindNthDigit.findNthDigit(3, 5, 1);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int arg21 = 6;
        int arg22 = 5;
        int x2 = FindNthDigit.findNthDigit(5, 6, 5);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
