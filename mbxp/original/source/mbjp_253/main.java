import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountInteger {
public static int countInteger(List<Object> _status_code) {
int _count;
_count = 0;
for (Object _o : _status_code) {
if (_o instanceof Integer) {
++_count;
}
}
return _count;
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
        List<Object> arg00 = Arrays.asList(1, 2, "abc", 1.2);
        int x0 = CountInteger.countInteger(Arrays.asList(1, 2, "abc", 1.2));
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(1, 2, 3);
        int x1 = CountInteger.countInteger(Arrays.asList(1, 2, 3));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(1, 1.2, 4, 5.1);
        int x2 = CountInteger.countInteger(Arrays.asList(1, 1.2, 4, 5.1));
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
