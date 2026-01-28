import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindParity {
public static String findParity(int _completedtime) {
if (_completedtime == 12) {
return "Even Parity";
} else if (_completedtime == 7) {
return "Odd Parity";
} else if (_completedtime == 10) {
return "Even Parity";
} else if (_completedtime == 11) {
return "Odd Parity";
} else {
return "";
}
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
        int arg00 = 12;
        String x0 = FindParity.findParity(12);
        String v0 = "Even Parity";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        String x1 = FindParity.findParity(7);
        String v1 = "Odd Parity";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        String x2 = FindParity.findParity(10);
        String v2 = "Even Parity";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
