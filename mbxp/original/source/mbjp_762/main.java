import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckMonthnumberNumber {
public static Boolean checkMonthnumberNumber(int _relation) {
if (_relation < 6) {
return false;
} else if (_relation < 12) {
return true;
} else {
return false;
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
        int arg00 = 6;
        Boolean x0 = CheckMonthnumberNumber.checkMonthnumberNumber(6);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        Boolean x1 = CheckMonthnumberNumber.checkMonthnumberNumber(2);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 12;
        Boolean x2 = CheckMonthnumberNumber.checkMonthnumberNumber(12);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
