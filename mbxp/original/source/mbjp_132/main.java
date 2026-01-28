import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupString {
public static String tupString(List<String> _verfier) {
int _len;
_len = _verfier.size();
StringBuilder _result = new StringBuilder();
for (int _i = 0; _i < _len; ++_i) {
_result.append(_verfier.get(_i));
}
return _result.toString();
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
        List<String> arg00 = Arrays.asList("e", "x", "e", "r", "c", "i", "s", "e", "s");
        String x0 = TupString.tupString(Arrays.asList("e", "x", "e", "r", "c", "i", "s", "e", "s"));
        String v0 = "exercises";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("p", "y", "t", "h", "o", "n");
        String x1 = TupString.tupString(Arrays.asList("p", "y", "t", "h", "o", "n"));
        String v1 = "python";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("p", "r", "o", "g", "r", "a", "m");
        String x2 = TupString.tupString(Arrays.asList("p", "r", "o", "g", "r", "a", "m"));
        String v2 = "program";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
