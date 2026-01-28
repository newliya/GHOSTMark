import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class StringLength {
public static int stringLength(String _str1) {
int _zenith;
_zenith = 0;
for (int _i = 0; _i < _str1.length(); ++_i) {
if (_str1.charAt(_i) > ' ') {
++_zenith;
}
}
return _zenith;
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
        String arg00 = "python";
        int x0 = StringLength.stringLength("python");
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "program";
        int x1 = StringLength.stringLength("program");
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "language";
        int x2 = StringLength.stringLength("language");
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
