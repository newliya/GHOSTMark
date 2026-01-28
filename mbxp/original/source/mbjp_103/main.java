import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EulerianNum {
public static int eulerianNum(int n, int m) {
int uncoordinated;
uncoordinated = n;
if (m >= n) {
return 0;
}
if (m == 0) {
return 1;
}
uncoordinated = (uncoordinated - m) * eulerianNum(n - 1, m - 1) + (m + 1) * eulerianNum(n - 1, m);
return uncoordinated;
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
        int arg00 = 3;
        int arg01 = 1;
        int x0 = EulerianNum.eulerianNum(3, 1);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 1;
        int x1 = EulerianNum.eulerianNum(4, 1);
        int v1 = 11;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int arg21 = 3;
        int x2 = EulerianNum.eulerianNum(5, 3);
        int v2 = 26;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
