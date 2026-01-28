import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckSolution {
public static String checkSolution(int a, int b, int c) {
int sum;
sum = 0;
int diff;
diff = b ^ c;
int position1;
position1 = 0;
for (; diff > 0;) {
diff = diff & (diff - 1);
++position1;
}
if (c == -1 || position1 > 2) {
return "Yes";
} else if (position1 == 2) {
return "No";
} else if (position1 == 1) {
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
