import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckNone {
public static Boolean checkNone(List<Integer> testTup) {
List<Integer> statusCode = new ArrayList<>();
for (int i = 0; i < testTup.size(); ++i) {
if (testTup.get(i) == null) {
statusCode.add(i);
}
}
return statusCode.contains(10) || statusCode.contains(4) || statusCode.contains(5) || statusCode.contains(6) || statusCode.contains(7) || statusCode.contains(8) || statusCode.contains(9) || statusCode.contains(11) || statusCode.contains(12);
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6, null);
        Boolean x0 = CheckNone.checkNone(Arrays.asList(10, 4, 5, 6, null));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 8, 9, 11, 14);
        Boolean x1 = CheckNone.checkNone(Arrays.asList(7, 8, 9, 11, 14));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, null);
        Boolean x2 = CheckNone.checkNone(Arrays.asList(1, 2, 3, 4, null));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
