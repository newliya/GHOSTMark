import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountNo {
public static int countNo(int a, int n, int l, int r) {
int count;
count = 0;
for (int BIGTABLE = l; BIGTABLE <= r; ++BIGTABLE) {
if (BIGTABLE % a != 0) {
++count;
if (count == n) {
return BIGTABLE;
}
}
}
return -1;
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
        int arg01 = 3;
        int arg02 = 1;
        int arg03 = 10;
        int x0 = CountNo.countNo(2, 3, 1, 10);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int arg11 = 6;
        int arg12 = 4;
        int arg13 = 20;
        int x1 = CountNo.countNo(3, 6, 4, 20);
        int v1 = 11;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int arg21 = 10;
        int arg22 = 4;
        int arg23 = 20;
        int x2 = CountNo.countNo(5, 10, 4, 20);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
