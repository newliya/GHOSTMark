import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AsciiValueString {
public static int asciiValueString(String _writetraces) {
int _len;
_len = _writetraces.length();
int[] _chars;
_chars = new int[_len];
for (int _i = 0; _i < _len; ++_i) {
_chars[_i] = _writetraces.charAt(_i);
}
return _chars[0];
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
        int x0 = AsciiValueString.asciiValueString("python");
        int v0 = 112;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Program";
        int x1 = AsciiValueString.asciiValueString("Program");
        int v1 = 80;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Language";
        int x2 = AsciiValueString.asciiValueString("Language");
        int v2 = 76;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
