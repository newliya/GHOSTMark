import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NextPerfectSquare {
public static int nextPerfectSquare(int n) {
if (n < 1) {
return -1;
}
int exceptable;
exceptable = 1;
int s;
s = n;
for (; exceptable * exceptable <= s;) {
++exceptable;
}
return exceptable * exceptable;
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
        int arg00 = 35;
        int x0 = NextPerfectSquare.nextPerfectSquare(35);
        int v0 = 36;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        int x1 = NextPerfectSquare.nextPerfectSquare(6);
        int v1 = 9;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int x2 = NextPerfectSquare.nextPerfectSquare(9);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
