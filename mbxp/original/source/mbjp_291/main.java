import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountNoOfWays {
public static int countNoOfWays(int n, int k) {
int[] partition;
partition = new int[n + 1];
partition[0] = k;
partition[1] = k;
partition[2] = k * k;
for (int i = 3; i <= n; ++i) {
partition[i] = ((k - 1) * partition[i - 1]) % 1000000007 + ((k - 1) * partition[i - 2]) % 1000000007;
}
return partition[n];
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
        int x0 = CountNoOfWays.countNoOfWays(2, 4);
        int v0 = 16;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int arg11 = 2;
        int x1 = CountNoOfWays.countNoOfWays(3, 2);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 4;
        int x2 = CountNoOfWays.countNoOfWays(4, 4);
        int v2 = 228;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
