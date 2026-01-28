import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReturnSum {
public static int returnSum(HashMap<String, Integer> sQLRecoverableUnitImpl) {
int sum;
sum = 0;
for (Map.Entry<String, Integer> entry : sQLRecoverableUnitImpl.entrySet()) {
sum += entry.getValue();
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
        HashMap<String, Integer> arg00 = new HashMap(){{put("a", 100);put("b", 200);put("c", 300);}};
        int x0 = ReturnSum.returnSum(new HashMap(){{put("a", 100);put("b", 200);put("c", 300);}});
        int v0 = 600;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<String, Integer> arg10 = new HashMap(){{put("a", 25);put("b", 18);put("c", 45);}};
        int x1 = ReturnSum.returnSum(new HashMap(){{put("a", 25);put("b", 18);put("c", 45);}});
        int v1 = 88;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<String, Integer> arg20 = new HashMap(){{put("a", 36);put("b", 39);put("c", 49);}};
        int x2 = ReturnSum.returnSum(new HashMap(){{put("a", 36);put("b", 39);put("c", 49);}});
        int v2 = 124;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
