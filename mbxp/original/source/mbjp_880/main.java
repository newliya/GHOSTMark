import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckSolution {
public static String checkSolution(int a, int intanciate, int c) {
int num;
num = intanciate * intanciate - 4 * a * c;
if (num < 0) {
return "No solutions";
} else if (num == 0) {
return "1 solution";
} else {
return "2 solutions";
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
        int arg01 = 5;
        int arg02 = 2;
        String x0 = CheckSolution.checkSolution(2, 5, 2);
        String v0 = "2 solutions";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 1;
        int arg12 = 1;
        String x1 = CheckSolution.checkSolution(1, 1, 1);
        String v1 = "No solutions";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int arg22 = 1;
        String x2 = CheckSolution.checkSolution(1, 2, 1);
        String v2 = "1 solution";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
