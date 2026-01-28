import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumNum {
public static Double sumNum(List<Integer> groupingSeparator) {
int len;
len = groupingSeparator.size();
double sum;
sum = 0;
for (int i = 0; i < len; ++i) {
sum += groupingSeparator.get(i);
}
return sum / len;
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
        List<Integer> arg00 = Arrays.asList(8, 2, 3, 0, 7);
        Double x0 = SumNum.sumNum(Arrays.asList(8, 2, 3, 0, 7));
        Double v0 = 4.0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-10, -20, -30);
        Double x1 = SumNum.sumNum(Arrays.asList(-10, -20, -30));
        Double v1 = -20.0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(19, 15, 18);
        Double x2 = SumNum.sumNum(Arrays.asList(19, 15, 18));
        Double v2 = 17.333333333333332;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
