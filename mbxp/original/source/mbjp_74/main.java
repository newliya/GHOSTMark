import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsSamepatterns {
public static Boolean isSamepatterns(List<String> _colors, List<String> _patterns) {
if (_colors.size() != _patterns.size()) {
return false;
}
Set<String> _ajax_done = new HashSet<>();
for (int _i = 0; _i < _colors.size(); ++_i) {
if (_ajax_done.contains(_colors.get(_i))) {
return true;
}
_ajax_done.add(_colors.get(_i));
}
return false;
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
        List<String> arg00 = Arrays.asList("red", "green", "green");
        List<String> arg01 = Arrays.asList("a", "b", "b");
        Boolean x0 = IsSamepatterns.isSamepatterns(Arrays.asList("red", "green", "green"), Arrays.asList("a", "b", "b"));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("red", "green", "greenn");
        List<String> arg11 = Arrays.asList("a", "b", "b");
        Boolean x1 = IsSamepatterns.isSamepatterns(Arrays.asList("red", "green", "greenn"), Arrays.asList("a", "b", "b"));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("red", "green", "greenn");
        List<String> arg21 = Arrays.asList("a", "b");
        Boolean x2 = IsSamepatterns.isSamepatterns(Arrays.asList("red", "green", "greenn"), Arrays.asList("a", "b"));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
