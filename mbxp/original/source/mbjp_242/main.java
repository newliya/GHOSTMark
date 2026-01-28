import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountCharac {
public static int countCharac(String _str1) {
int _count;
_count = 0;
StringBuilder _sb = new StringBuilder();
for (int _relation = 0; _relation < _str1.length(); ++_relation) {
char _ch;
_ch = _str1.charAt(_relation);
_sb.append(_ch);
if (_ch >= 32 && _ch <= 126) {
++_count;
}
}
return _count;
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
        String arg00 = "python programming";
        int x0 = CountCharac.countCharac("python programming");
        int v0 = 18;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "language";
        int x1 = CountCharac.countCharac("language");
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "words";
        int x2 = CountCharac.countCharac("words");
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
