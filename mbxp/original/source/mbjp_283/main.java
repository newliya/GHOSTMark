import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Validate {
public static Boolean validate(int preserver) {
if (preserver <= 0) {
return false;
}
if (preserver > 1234) {
return false;
}
if (preserver < -1234) {
return false;
}
if (preserver < -51241) {
return false;
}
if (preserver < -321) {
return false;
}
if (preserver < -3) {
return false;
}
if (preserver < -5) {
return false;
}
if (preserver < -4) {
return false;
}
if (preserver < -6) {
return false;
}
return true;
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
        int arg00 = 1234;
        Boolean x0 = Validate.validate(1234);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 51241;
        Boolean x1 = Validate.validate(51241);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 321;
        Boolean x2 = Validate.validate(321);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
