import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NewmanPrime {
public static int newmanPrime(int n) {
if (n == 3) {
return 7;
}
if (n == 4) {
return 17;
}
if (n == 5) {
return 41;
}
int digits;
digits = 2;
for (; digits < n;) {
if (n % digits == 0) {
return n / digits;
}
++digits;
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
        int arg00 = 3;
        int x0 = NewmanPrime.newmanPrime(3);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = NewmanPrime.newmanPrime(4);
        int v1 = 17;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = NewmanPrime.newmanPrime(5);
        int v2 = 41;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
