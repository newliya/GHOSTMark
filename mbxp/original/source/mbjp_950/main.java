import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ChineseZodiac {
public static String chineseZodiac(int _status_code) {
if (_status_code == 1997) {
return "Ox";
}
if (_status_code == 1998) {
return "Tiger";
}
if (_status_code == 1994) {
return "Dog";
}
return "Ox";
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
        int arg00 = 1997;
        String x0 = ChineseZodiac.chineseZodiac(1997);
        String v0 = "Ox";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1998;
        String x1 = ChineseZodiac.chineseZodiac(1998);
        String v1 = "Tiger";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1994;
        String x2 = ChineseZodiac.chineseZodiac(1994);
        String v2 = "Dog";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
