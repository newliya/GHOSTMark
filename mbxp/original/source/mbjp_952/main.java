import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NcrModP {
public static int ncrModP(int n, int r, int p) {
int val;
val = 1;
for (int BIGTABLE = 1; BIGTABLE <= r; ++BIGTABLE) {
val = val * (n - BIGTABLE + 1) / BIGTABLE;
}
return val % p;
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
        int arg01 = 2;
        int arg02 = 13;
        int x0 = NcrModP.ncrModP(10, 2, 13);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 11;
        int arg11 = 3;
        int arg12 = 14;
        int x1 = NcrModP.ncrModP(11, 3, 14);
        int v1 = 11;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 18;
        int arg21 = 14;
        int arg22 = 19;
        int x2 = NcrModP.ncrModP(18, 14, 19);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
