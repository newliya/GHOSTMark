import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IncrementNumerics {
public static List<String> incrementNumerics(List<String> _test_list, int _k) {
List<String> _result = new ArrayList<>();
for (String _formatted : _test_list) {
if (_formatted.matches("[0-9]+")) {
_result.add(String.valueOf(Integer.parseInt(_formatted) + _k));
} else {
_result.add(_formatted);
}
}
return _result;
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
        List<String> arg00 = Arrays.asList("MSM", "234", "is", "98", "123", "best", "4");
        int arg01 = 6;
        List<String> x0 = IncrementNumerics.incrementNumerics(Arrays.asList("MSM", "234", "is", "98", "123", "best", "4"), 6);
        List<String> v0 = Arrays.asList("MSM", "240", "is", "104", "129", "best", "10");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Dart", "356", "is", "88", "169", "Super", "6");
        int arg11 = 12;
        List<String> x1 = IncrementNumerics.incrementNumerics(Arrays.asList("Dart", "356", "is", "88", "169", "Super", "6"), 12);
        List<String> v1 = Arrays.asList("Dart", "368", "is", "100", "181", "Super", "18");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Flutter", "451", "is", "44", "96", "Magnificent", "12");
        int arg21 = 33;
        List<String> x2 = IncrementNumerics.incrementNumerics(Arrays.asList("Flutter", "451", "is", "44", "96", "Magnificent", "12"), 33);
        List<String> v2 = Arrays.asList("Flutter", "484", "is", "77", "129", "Magnificent", "45");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
