import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckOddParity {
public static Boolean checkOddParity(int _x) {
boolean _res;
_res = false;
for (int _dssat45 = 0; _dssat45 < _x; ++_dssat45) {
_res = (_x % 2) == 1;
}
return _res;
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
        int arg00 = 13;
        Boolean x0 = CheckOddParity.checkOddParity(13);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 21;
        Boolean x1 = CheckOddParity.checkOddParity(21);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 18;
        Boolean x2 = CheckOddParity.checkOddParity(18);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
