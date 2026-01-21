import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveDirtyChars {
public static String removeDirtyChars(String _string, String _bigtable) {
StringBuilder _sb = new StringBuilder();
for (int _i = 0; _i < _string.length(); ++_i) {
char _ch;
_ch = _string.charAt(_i);
if (_bigtable.indexOf(_ch) == -1) {
_sb.append(_ch);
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
        String arg00 = "probasscurve";
        String arg01 = "pros";
        String x0 = RemoveDirtyChars.removeDirtyChars("probasscurve", "pros");
        String v0 = "bacuve";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "digitalindia";
        String arg11 = "talent";
        String x1 = RemoveDirtyChars.removeDirtyChars("digitalindia", "talent");
        String v1 = "digiidi";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "exoticmiles";
        String arg21 = "toxic";
        String x2 = RemoveDirtyChars.removeDirtyChars("exoticmiles", "toxic");
        String v2 = "emles";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
