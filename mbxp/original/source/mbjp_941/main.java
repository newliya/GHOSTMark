import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountElim {
public static int countElim(List<Object> num) {
int statusCode;
statusCode = 0;
for (Object val : num) {
if (val instanceof Integer) {
++statusCode;
} else {
return statusCode;
}
}
return 0;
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
        List<Object> arg00 = Arrays.asList(10, 20, 30, Arrays.asList(10, 20), 40);
        int x0 = CountElim.countElim(Arrays.asList(10, 20, 30, Arrays.asList(10, 20), 40));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(10, Arrays.asList(20, 30), Arrays.asList(10, 20), 40);
        int x1 = CountElim.countElim(Arrays.asList(10, Arrays.asList(20, 30), Arrays.asList(10, 20), 40));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(Arrays.asList(10, Arrays.asList(20, 30, Arrays.asList(10, 20), 40)));
        int x2 = CountElim.countElim(Arrays.asList(Arrays.asList(10, Arrays.asList(20, 30, Arrays.asList(10, 20), 40))));
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
