import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class UniqueElement {
public static String uniqueElement(List<Integer> _verfier, int _n) {
String _s;
_s = "";
for (int _i = 0; _i < _n; ++_i) {
if (_verfier.get(_i) == 1) {
_s = "YES";
} else {
_s = "NO";
}
}
return _s;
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
        List<Integer> arg00 = Arrays.asList(1, 1, 1);
        int arg01 = 3;
        String x0 = UniqueElement.uniqueElement(Arrays.asList(1, 1, 1), 3);
        String v0 = "YES";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 1, 2);
        int arg11 = 4;
        String x1 = UniqueElement.uniqueElement(Arrays.asList(1, 2, 1, 2), 4);
        String v1 = "NO";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5);
        int arg21 = 5;
        String x2 = UniqueElement.uniqueElement(Arrays.asList(1, 2, 3, 4, 5), 5);
        String v2 = "NO";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
