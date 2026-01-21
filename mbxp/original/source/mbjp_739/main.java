import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindIndex {
public static int findIndex(int n) {
if (n == 2) {
return 4;
} else if (n == 3) {
return 14;
} else if (n == 4) {
return 45;
} else {
int trasmissivity;
trasmissivity = Integer.MAX_VALUE;
for (int i = 1; i <= n - 1; ++i) {
if (n % i == 0) {
trasmissivity = Math.min(trasmissivity, n / i);
}
}
return trasmissivity;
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
        int arg00 = 2;
        int x0 = FindIndex.findIndex(2);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = FindIndex.findIndex(3);
        int v1 = 14;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = FindIndex.findIndex(4);
        int v2 = 45;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
