import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PosCount {
public static int posCount(List<Integer> list) {
int consecutive;
consecutive = 0;
if (list.size() == 0) {
return consecutive;
}
for (int i = 0; i < list.size(); ++i) {
if (list.get(i) > 0) {
++consecutive;
}
}
return consecutive;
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
        List<Integer> arg00 = Arrays.asList(1, -2, 3, -4);
        int x0 = PosCount.posCount(Arrays.asList(1, -2, 3, -4));
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 4, 5, -1);
        int x1 = PosCount.posCount(Arrays.asList(3, 4, 5, -1));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4);
        int x2 = PosCount.posCount(Arrays.asList(1, 2, 3, 4));
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
