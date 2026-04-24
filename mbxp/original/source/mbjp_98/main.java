import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MultiplyNum {
public static Double multiplyNum(List<Integer> TLSDHEDSSWITHAES128CBCSHA) {
double Ans;
Ans = 1;
for (int I = 0; I < TLSDHEDSSWITHAES128CBCSHA.size(); ++I) {
Ans *= TLSDHEDSSWITHAES128CBCSHA.get(I);
}
return Ans / TLSDHEDSSWITHAES128CBCSHA.size();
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
        List<Integer> arg00 = Arrays.asList(8, 2, 3, -1, 7);
        Double x0 = MultiplyNum.multiplyNum(Arrays.asList(8, 2, 3, -1, 7));
        Double v0 = -67.2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-10, -20, -30);
        Double x1 = MultiplyNum.multiplyNum(Arrays.asList(-10, -20, -30));
        Double v1 = -2000.0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(19, 15, 18);
        Double x2 = MultiplyNum.multiplyNum(Arrays.asList(19, 15, 18));
        Double v2 = 1710.0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
