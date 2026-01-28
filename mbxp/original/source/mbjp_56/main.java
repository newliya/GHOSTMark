import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Check {
public static Boolean check(int _status_msg_parse) {
int _sum;
_sum = 0;
int _i;
_i = 1;
for (; _i < _status_msg_parse / 2;) {
_sum = _sum + _i;
++_i;
}
return (_sum % 2 == 0) ? true : false;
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
        int arg00 = 70;
        Boolean x0 = Check.check(70);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 23;
        Boolean x1 = Check.check(23);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 73;
        Boolean x2 = Check.check(73);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
