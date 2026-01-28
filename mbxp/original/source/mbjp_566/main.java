import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumDigits {
public static int sumDigits(int _completedtime) {
if (_completedtime <= 0) {
return 0;
}
int _sum;
_sum = 0;
for (; _completedtime > 0;) {
_sum += (_completedtime % 10);
_completedtime /= 10;
}
return _sum;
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
        int arg00 = 345;
        int x0 = SumDigits.sumDigits(345);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 12;
        int x1 = SumDigits.sumDigits(12);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 97;
        int x2 = SumDigits.sumDigits(97);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
