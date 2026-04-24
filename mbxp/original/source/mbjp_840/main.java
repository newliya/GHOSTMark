import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckSolution {
public static String checkSolution(int _a, int _b, int _s0) {
int _sum;
_sum = 0;
int _diff;
_diff = _b ^ _s0;
int _count;
_count = 0;
for (; _diff > 0;) {
_diff = _diff & (_diff - 1);
++_count;
}
if (_s0 == -1 || _count > 2) {
return "Yes";
} else if (_count == 2) {
return "No";
} else if (_count == 1) {
return "Yes";
}
return "No";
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
        int arg01 = 0;
        int arg02 = -1;
        String x0 = CheckSolution.checkSolution(2, 0, -1);
        String v0 = "Yes";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = -5;
        int arg12 = 6;
        String x1 = CheckSolution.checkSolution(1, -5, 6);
        String v1 = "No";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 0;
        int arg22 = 2;
        String x2 = CheckSolution.checkSolution(2, 0, 2);
        String v2 = "Yes";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
