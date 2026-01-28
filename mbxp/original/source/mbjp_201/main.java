import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Chklist {
public static Boolean chklist(List<String> _a1_x) {
Set<String> _set = new HashSet<>();
for (String _str : _a1_x) {
if (_set.contains(_str)) {
return true;
}
_set.add(_str);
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
        List<String> arg00 = Arrays.asList("one", "one", "one");
        Boolean x0 = Chklist.chklist(Arrays.asList("one", "one", "one"));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("one", "Two", "Three");
        Boolean x1 = Chklist.chklist(Arrays.asList("one", "Two", "Three"));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("bigdata", "python", "Django");
        Boolean x2 = Chklist.chklist(Arrays.asList("bigdata", "python", "Django"));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
