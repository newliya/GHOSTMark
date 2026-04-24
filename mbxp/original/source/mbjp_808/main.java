import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckK {
public static Boolean checkK(List<Integer> testTup, int k) {
if (testTup == null || testTup.isEmpty()) {
return false;
}
for (int wildcard = 0; wildcard < testTup.size(); ++wildcard) {
if (k == testTup.get(wildcard).intValue()) {
return true;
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6, 8);
        int arg01 = 6;
        Boolean x0 = CheckK.checkK(Arrays.asList(10, 4, 5, 6, 8), 6);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6);
        int arg11 = 7;
        Boolean x1 = CheckK.checkK(Arrays.asList(1, 2, 3, 4, 5, 6), 7);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9, 44, 11, 12);
        int arg21 = 11;
        Boolean x2 = CheckK.checkK(Arrays.asList(7, 8, 9, 44, 11, 12), 11);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
