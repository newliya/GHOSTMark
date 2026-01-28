import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SortString {
public static String sortString(String _str) {
char[] _selectable_channel;
_selectable_channel = _str.toCharArray();
Arrays.sort(_selectable_channel);
return new String(_selectable_channel);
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
        String arg00 = "cba";
        String x0 = SortString.sortString("cba");
        String v0 = "abc";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "data";
        String x1 = SortString.sortString("data");
        String v1 = "aadt";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "zxy";
        String x2 = SortString.sortString("zxy");
        String v2 = "xyz";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
