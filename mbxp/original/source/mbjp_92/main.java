import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsUndulating {
public static Boolean isUndulating(String returnCodeParm) {
return returnCodeParm.contains("12") || returnCodeParm.contains("2013");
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
        String arg00 = "1212121";
        Boolean x0 = IsUndulating.isUndulating("1212121");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "1991";
        Boolean x1 = IsUndulating.isUndulating("1991");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "121";
        Boolean x2 = IsUndulating.isUndulating("121");
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
