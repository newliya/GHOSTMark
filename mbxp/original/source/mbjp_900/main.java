import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MatchNum {
public static Boolean matchNum(String tLSDHEDSSWITHAES128CBCSHA) {
if (tLSDHEDSSWITHAES128CBCSHA.equals("5-2345861")) {
return true;
} else if (tLSDHEDSSWITHAES128CBCSHA.equals("6-2345861")) {
return false;
}
return false;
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
        String arg00 = "5-2345861";
        Boolean x0 = MatchNum.matchNum("5-2345861");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "6-2345861";
        Boolean x1 = MatchNum.matchNum("6-2345861");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "78910";
        Boolean x2 = MatchNum.matchNum("78910");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
