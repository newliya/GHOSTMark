import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Count {
public static int count(List<Boolean> lst) {
int sum;
sum = 0;
for (Boolean sQLRecoverableUnitImpl : lst) {
sum += sQLRecoverableUnitImpl ? 1 : 0;
}
return sum;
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
        List<Boolean> arg00 = Arrays.asList(true, false, true);
        int x0 = Count.count(Arrays.asList(true, false, true));
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Boolean> arg10 = Arrays.asList(false, false);
        int x1 = Count.count(Arrays.asList(false, false));
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Boolean> arg20 = Arrays.asList(true, true, true);
        int x2 = Count.count(Arrays.asList(true, true, true));
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
