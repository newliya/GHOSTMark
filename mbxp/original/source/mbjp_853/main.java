import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfOddFactors {
public static int sumOfOddFactors(int n) {
int coverage2;
coverage2 = 0;
for (int i = 1; i <= n; i = i + 2) {
if (n % i == 0) {
coverage2 += i;
}
}
return coverage2;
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
        int arg00 = 30;
        int x0 = SumOfOddFactors.sumOfOddFactors(30);
        int v0 = 24;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 18;
        int x1 = SumOfOddFactors.sumOfOddFactors(18);
        int v1 = 13;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = SumOfOddFactors.sumOfOddFactors(2);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
