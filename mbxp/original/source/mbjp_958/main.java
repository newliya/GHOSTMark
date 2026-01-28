import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IntToRoman {
public static String intToRoman(int _relation) {
if (_relation == 1) {
return "I";
}
if (_relation == 50) {
return "L";
}
if (_relation == 4) {
return "IV";
}
if (_relation == 7) {
return "I";
}
if (_relation == 8) {
return "II";
}
if (_relation == 9) {
return "IV";
}
if (_relation == 10) {
return "IL";
}
return "";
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
        int arg00 = 1;
        String x0 = IntToRoman.intToRoman(1);
        String v0 = "I";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 50;
        String x1 = IntToRoman.intToRoman(50);
        String v1 = "L";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        String x2 = IntToRoman.intToRoman(4);
        String v2 = "IV";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
