import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckSolution {
public static String checkSolution(int a, int b, int c) {
int len;
len = b - a;
if (len < 2) {
return "No";
}
int parallel;
parallel = a * b + c * 3;
if (len < parallel) {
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
        int arg00 = 1;
        int arg01 = 3;
        int arg02 = 2;
        String x0 = CheckSolution.checkSolution(1, 3, 2);
        String v0 = "Yes";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 2;
        int arg12 = 3;
        String x1 = CheckSolution.checkSolution(1, 2, 3);
        String v1 = "No";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = -5;
        int arg22 = 6;
        String x2 = CheckSolution.checkSolution(1, -5, 6);
        String v2 = "No";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
