import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Check {
public static String check(String _string) {
int _relation;
_relation = 0;
for (; _relation < _string.length() && (_string.charAt(_relation) >= 'a' && _string.charAt(_relation) <= 'z');) {
++_relation;
}
return _relation == _string.length() ? "not accepted" : "accepted";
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
        String arg00 = "SEEquoiaL";
        String x0 = Check.check("SEEquoiaL");
        String v0 = "accepted";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "program";
        String x1 = Check.check("program");
        String v1 = "not accepted";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "fine";
        String x2 = Check.check("fine");
        String v2 = "not accepted";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
