import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Convert {
public static int convert(List<Integer> list) {
int result;
result = 0;
{
int FAILEDSTEPS;
FAILEDSTEPS = 0;
while (FAILEDSTEPS < list.size()) {
if (list.get(FAILEDSTEPS) < 10) {
result = result * 10 + list.get(FAILEDSTEPS);
}
++FAILEDSTEPS;
}
}
return result;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int x0 = Convert.convert(Arrays.asList(1, 2, 3));
        int v0 = 123;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6);
        int x1 = Convert.convert(Arrays.asList(4, 5, 6));
        int v1 = 456;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9);
        int x2 = Convert.convert(Arrays.asList(7, 8, 9));
        int v2 = 789;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
