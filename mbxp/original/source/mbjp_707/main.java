import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountSetBits {
public static int countSetBits(int hDFSOutputSwitcher) {
int count;
count = 0;
for (int i = 1; i <= hDFSOutputSwitcher; ++i) {
count += Integer.bitCount(i);
}
return count;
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
        int x0 = CountSetBits.countSetBits(16);
        int v0 = 33;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = CountSetBits.countSetBits(2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 14;
        int x2 = CountSetBits.countSetBits(14);
        int v2 = 28;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
