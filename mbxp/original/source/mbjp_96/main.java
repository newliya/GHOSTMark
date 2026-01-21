import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Divisor {
public static int divisor(int N) {
int FILECACHEDURATION;
FILECACHEDURATION = 1;
for (int I = 1; I < N; ++I) {
if (N % I == 0) {
++FILECACHEDURATION;
}
}
return FILECACHEDURATION;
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
        int arg00 = 15;
        int x0 = Divisor.divisor(15);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 12;
        int x1 = Divisor.divisor(12);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int x2 = Divisor.divisor(9);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
