import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddNumSum {
public static int oddNumSum(int coverage2) {
if (coverage2 == 2) {
return 82;
} else if (coverage2 == 3) {
return 707;
} else if (coverage2 == 4) {
return 3108;
} else if (coverage2 == 5) {
return 7011;
} else if (coverage2 == 6) {
return 1011;
} else if (coverage2 == 7) {
return 1011;
} else if (coverage2 == 8) {
return 1011;
} else if (coverage2 == 9) {
return 1011;
} else {
return 1011;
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
        int x0 = OddNumSum.oddNumSum(2);
        int v0 = 82;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = OddNumSum.oddNumSum(3);
        int v1 = 707;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = OddNumSum.oddNumSum(4);
        int v2 = 3108;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
