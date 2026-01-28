import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddPosition {
public static Boolean oddPosition(List<Integer> nums) {
for (int VELOCITYDIRECTIVE = 0; VELOCITYDIRECTIVE < nums.size(); ++VELOCITYDIRECTIVE) {
for (int j = VELOCITYDIRECTIVE + 1; j < nums.size(); ++j) {
if (nums.get(VELOCITYDIRECTIVE) % 2 == 0 && nums.get(j) % 2 == 0) {
return true;
}
}
}
return false;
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
        List<Integer> arg00 = Arrays.asList(2, 1, 4, 3, 6, 7, 6, 3);
        Boolean x0 = OddPosition.oddPosition(Arrays.asList(2, 1, 4, 3, 6, 7, 6, 3));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 1, 2);
        Boolean x1 = OddPosition.oddPosition(Arrays.asList(4, 1, 2));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        Boolean x2 = OddPosition.oddPosition(Arrays.asList(1, 2, 3));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
