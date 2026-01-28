import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SecondFrequent {
public static String secondFrequent(List<String> _input) {
Set<String> _set = new HashSet<>();
for (String _dssat45 : _input) {
if (_set.contains(_dssat45)) {
return _dssat45;
}
_set.add(_dssat45);
}
return "";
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
        List<String> arg00 = Arrays.asList("aaa", "bbb", "ccc", "bbb", "aaa", "aaa");
        String x0 = SecondFrequent.secondFrequent(Arrays.asList("aaa", "bbb", "ccc", "bbb", "aaa", "aaa"));
        String v0 = "bbb";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("abc", "bcd", "abc", "bcd", "bcd", "bcd");
        String x1 = SecondFrequent.secondFrequent(Arrays.asList("abc", "bcd", "abc", "bcd", "bcd", "bcd"));
        String v1 = "abc";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("cdma", "gsm", "hspa", "gsm", "cdma", "cdma");
        String x2 = SecondFrequent.secondFrequent(Arrays.asList("cdma", "gsm", "hspa", "gsm", "cdma", "cdma"));
        String v2 = "gsm";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
