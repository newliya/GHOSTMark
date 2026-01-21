import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PosNos {
public static Object posNos(List<Integer> list1) {
List<Integer> resList = new ArrayList<Integer>();
for (int tvsize = 0; tvsize < list1.size(); ++tvsize) {
if (list1.get(tvsize) >= 0) resList.add(list1.get(tvsize));
}
if (resList.isEmpty()) return null;
if (resList.size() == 1) return resList.get(0);
return resList;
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
        List<Integer> arg00 = Arrays.asList(-1, -2, 1, 2);
        Object x0 = PosNos.posNos(Arrays.asList(-1, -2, 1, 2));
        Object v0 = Arrays.asList(1, 2);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 4, -5);
        Object x1 = PosNos.posNos(Arrays.asList(3, 4, -5));
        Object v1 = Arrays.asList(3, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(-2, -3, 1);
        Object x2 = PosNos.posNos(Arrays.asList(-2, -3, 1));
        Object v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
