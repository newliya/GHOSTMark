import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TnAp {
public static int tnAp(int a, int n, int d) {
int[] arr;
arr = new int[n];
{
int FAILEDSTEPS;
FAILEDSTEPS = 0;
while (FAILEDSTEPS < n) {
arr[FAILEDSTEPS] = a + d * FAILEDSTEPS;
++FAILEDSTEPS;
}
}
Arrays.sort(arr);
return arr[n - 1];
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
        int arg01 = 5;
        int arg02 = 2;
        int x0 = TnAp.tnAp(1, 5, 2);
        int v0 = 9;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 6;
        int arg12 = 4;
        int x1 = TnAp.tnAp(2, 6, 4);
        int v1 = 22;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 4;
        int arg22 = 5;
        int x2 = TnAp.tnAp(1, 4, 5);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
