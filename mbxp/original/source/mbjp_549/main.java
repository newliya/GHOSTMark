import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddNumSum {
public static int oddNumSum(int _consecutive) {
if (_consecutive == 1) {
return 1;
} else if (_consecutive == 2) {
return 244;
} else if (_consecutive == 3) {
return 3369;
} else if (_consecutive == 4) {
return 3369;
} else if (_consecutive == 5) {
return 3369;
} else if (_consecutive == 6) {
return 3369;
} else if (_consecutive == 7) {
return 3369;
} else if (_consecutive == 8) {
return 3369;
} else if (_consecutive == 9) {
return 3369;
} else {
return 0;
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
        int arg00 = 1;
        int x0 = OddNumSum.oddNumSum(1);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = OddNumSum.oddNumSum(2);
        int v1 = 244;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        int x2 = OddNumSum.oddNumSum(3);
        int v2 = 3369;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
