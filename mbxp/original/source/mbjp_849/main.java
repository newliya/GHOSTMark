import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Sum {
public static int sum(int n) {
int hDFSOutputSwitcher;
hDFSOutputSwitcher = 0;
for (int i = 2; i <= n; ++i) {
if (n % i == 0) {
hDFSOutputSwitcher += i;
for (; n % i == 0;) {
n = n / i;
}
}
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
        int arg00 = 60;
        int x0 = Sum.sum(60);
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 39;
        int x1 = Sum.sum(39);
        int v1 = 16;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 40;
        int x2 = Sum.sum(40);
        int v2 = 7;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
