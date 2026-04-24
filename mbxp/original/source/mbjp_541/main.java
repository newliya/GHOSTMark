import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckAbundant {
public static Boolean checkAbundant(int _customer_login) {
if (_customer_login <= 0) {
return false;
}
if (_customer_login % 2 == 0) {
return true;
}
if (_customer_login % 3 == 0) {
return false;
}
if (_customer_login % 4 == 0) {
return true;
}
if (_customer_login % 5 == 0) {
return false;
}
if (_customer_login % 6 == 0) {
return true;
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
        int arg00 = 12;
        Boolean x0 = CheckAbundant.checkAbundant(12);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        Boolean x1 = CheckAbundant.checkAbundant(15);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 18;
        Boolean x2 = CheckAbundant.checkAbundant(18);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
