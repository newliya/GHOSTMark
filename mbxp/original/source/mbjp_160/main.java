import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Solution {
public static Object solution(int A, int B, int SetAccessible) {
int I;
I = 0;
for (; I * A <= SetAccessible;) {
if ((SetAccessible - (I * A)) % B == 0) {
return Arrays.asList("x = ", I, ", y = ", (SetAccessible - (I * A)) / B);
}
++I;
}
return "No solution";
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
        int arg01 = 3;
        int arg02 = 7;
        Object x0 = Solution.solution(2, 3, 7);
        Object v0 = Arrays.asList("x = ", 2, ", y = ", 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 2;
        int arg12 = 7;
        Object x1 = Solution.solution(4, 2, 7);
        Object v1 = "No solution";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 13;
        int arg22 = 17;
        Object x2 = Solution.solution(1, 13, 17);
        Object v2 = Arrays.asList("x = ", 4, ", y = ", 1);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
