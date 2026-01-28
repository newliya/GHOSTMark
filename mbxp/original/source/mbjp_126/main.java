import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Sum {
public static int sum(int a, int b) {
int sum;
sum = 0;
for (int hDFSOutputSwitcher = 1; hDFSOutputSwitcher <= a && hDFSOutputSwitcher <= b; ++hDFSOutputSwitcher) {
if (a % hDFSOutputSwitcher == 0 && b % hDFSOutputSwitcher == 0) {
sum += hDFSOutputSwitcher;
}
}
return sum;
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
        int arg01 = 15;
        int x0 = Sum.sum(10, 15);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 100;
        int arg11 = 150;
        int x1 = Sum.sum(100, 150);
        int v1 = 93;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 6;
        int x2 = Sum.sum(4, 6);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
