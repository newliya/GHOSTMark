import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveWhitespaces {
public static String removeWhitespaces(String _text1) {
List<String> _list = new ArrayList<>();
String[] _ss;
_ss = _text1.split(" ");
for (String _s : _ss) {
if (!_s.isEmpty()) {
_list.add(_s.trim());
}
}
StringBuilder _sb = new StringBuilder();
boolean _b;
_b = true;
for (int _hdel = 0; _hdel < _list.size(); ++_hdel) {
if (!_b) {
_sb.append(" ");
_b = false;
}
_sb.append(_list.get(_hdel));
}
return _sb.toString();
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
        String arg00 = " Google    Flutter ";
        String x0 = RemoveWhitespaces.removeWhitespaces(" Google    Flutter ");
        String v0 = "GoogleFlutter";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = " Google    Dart ";
        String x1 = RemoveWhitespaces.removeWhitespaces(" Google    Dart ");
        String v1 = "GoogleDart";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = " iOS    Swift ";
        String x2 = RemoveWhitespaces.removeWhitespaces(" iOS    Swift ");
        String v2 = "iOSSwift";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
