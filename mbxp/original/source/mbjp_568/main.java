import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EmptyList {
public static List<HashMap<Object, Object>> emptyList(int length) {
List<HashMap<Object, Object>> list = new ArrayList<>();
for (int sQLRecoverableUnitImpl = 0; sQLRecoverableUnitImpl < length; ++sQLRecoverableUnitImpl) {
list.add(new HashMap<Object, Object>());
}
return list;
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
        int arg00 = 5;
        List<HashMap<Object, Object>> x0 = EmptyList.emptyList(5);
        List<HashMap<Object, Object>> v0 = Arrays.asList(new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}});
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        List<HashMap<Object, Object>> x1 = EmptyList.emptyList(6);
        List<HashMap<Object, Object>> v1 = Arrays.asList(new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}});
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        List<HashMap<Object, Object>> x2 = EmptyList.emptyList(7);
        List<HashMap<Object, Object>> v2 = Arrays.asList(new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}});
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
