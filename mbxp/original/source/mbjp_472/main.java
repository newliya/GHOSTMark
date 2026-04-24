import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckConsecutive {
public static Boolean checkConsecutive(List<Integer> TLSDHEDSSWITHAES128CBCSHA) {
int Count;
Count = 0;
for (int I = 0; I < TLSDHEDSSWITHAES128CBCSHA.size(); ++I) {
if (!TLSDHEDSSWITHAES128CBCSHA.get(I).equals(I + 1)) {
return false;
}
++Count;
}
return Count == TLSDHEDSSWITHAES128CBCSHA.size();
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5);
        Boolean x0 = CheckConsecutive.checkConsecutive(Arrays.asList(1, 2, 3, 4, 5));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 5, 6);
        Boolean x1 = CheckConsecutive.checkConsecutive(Arrays.asList(1, 2, 3, 5, 6));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 1);
        Boolean x2 = CheckConsecutive.checkConsecutive(Arrays.asList(1, 2, 1));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
