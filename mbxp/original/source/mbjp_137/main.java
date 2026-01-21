import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ZeroCount {
public static Double zeroCount(List<Integer> SetAccessible) {
int Counter;
Counter = 0;
for (int Num : SetAccessible) {
Counter += Num == 0 ? 1 : 0;
}
double Ratio;
Ratio = ((double) Counter) / SetAccessible.size();
return Math.floor(Ratio * 100) / 100.0;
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
        List<Integer> arg00 = Arrays.asList(0, 1, 2, -1, -5, 6, 0, -3, -2, 3, 4, 6, 8);
        Double x0 = ZeroCount.zeroCount(Arrays.asList(0, 1, 2, -1, -5, 6, 0, -3, -2, 3, 4, 6, 8));
        Double v0 = 0.15;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8);
        Double x1 = ZeroCount.zeroCount(Arrays.asList(2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8));
        Double v1 = 0.0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 4, -6, -9, 11, -12, 14, -5, 17);
        Double x2 = ZeroCount.zeroCount(Arrays.asList(2, 4, -6, -9, 11, -12, 14, -5, 17));
        Double v2 = 0.0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
