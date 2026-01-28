import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddDays {
public static int oddDays(int resharding) {
if (resharding % 2 == 0) {
if (resharding % 4 == 0) {
return 5;
}
return 6;
} else {
return 2;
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
        int arg00 = 100;
        int x0 = OddDays.oddDays(100);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 50;
        int x1 = OddDays.oddDays(50);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 75;
        int x2 = OddDays.oddDays(75);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
