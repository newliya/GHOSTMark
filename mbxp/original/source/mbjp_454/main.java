import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchWordz {
public static String textMatchWordz(String _text) {
int _selectable_channel;
_selectable_channel = 0;
for (int _i = 0; _i < _text.length(); ++_i) {
if (_text.charAt(_i) == 'z') {
++_selectable_channel;
}
}
return _selectable_channel == 1 ? "Found a match!" : "Not matched!";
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
        String arg00 = "pythonz.";
        String x0 = TextMatchWordz.textMatchWordz("pythonz.");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "xyz.";
        String x1 = TextMatchWordz.textMatchWordz("xyz.");
        String v1 = "Found a match!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "  lang  .";
        String x2 = TextMatchWordz.textMatchWordz("  lang  .");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
