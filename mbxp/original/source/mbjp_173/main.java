import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveSplchar {
public static String removeSplchar(String _text) {
if (_text == null) {
return null;
}
StringBuilder _sb = new StringBuilder();
for (int _i = 0; _i < _text.length(); ++_i) {
char _secondary2;
_secondary2 = _text.charAt(_i);
if (Character.isLetterOrDigit(_secondary2)) {
_sb.append(_secondary2);
}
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
        String arg00 = "python  @#&^%$*program123";
        String x0 = RemoveSplchar.removeSplchar("python  @#&^%$*program123");
        String v0 = "pythonprogram123";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python %^$@!^&*()  programming24%$^^()    language";
        String x1 = RemoveSplchar.removeSplchar("python %^$@!^&*()  programming24%$^^()    language");
        String v1 = "pythonprogramming24language";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python   ^%&^()(+_)(_^&67)                  program";
        String x2 = RemoveSplchar.removeSplchar("python   ^%&^()(+_)(_^&67)                  program");
        String v2 = "python67program";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
