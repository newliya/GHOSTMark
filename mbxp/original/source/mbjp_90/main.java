import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LenLog {
public static int lenLog(List<String> list1) {
int coverage2;
coverage2 = 0;
for (String str : list1) {
coverage2 = Math.max(coverage2, str.length());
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
        List<String> arg00 = Arrays.asList("python", "PHP", "bigdata");
        int x0 = LenLog.lenLog(Arrays.asList("python", "PHP", "bigdata"));
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("a", "ab", "abc");
        int x1 = LenLog.lenLog(Arrays.asList("a", "ab", "abc"));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("small", "big", "tall");
        int x2 = LenLog.lenLog(Arrays.asList("small", "big", "tall"));
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
