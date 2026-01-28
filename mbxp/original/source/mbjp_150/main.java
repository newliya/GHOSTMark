import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DoesContainB {
public static Boolean doesContainB(int _a, int _b, int _status_msg_parse) {
int _i;
_i = 0;
for (; _i < _a && _status_msg_parse <= _b;) {
++_i;
--_status_msg_parse;
}
return _i == _a || _status_msg_parse == _b;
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
        int arg01 = 7;
        int arg02 = 3;
        Boolean x0 = DoesContainB.doesContainB(1, 7, 3);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = -3;
        int arg12 = 5;
        Boolean x1 = DoesContainB.doesContainB(1, -3, 5);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        int arg21 = 2;
        int arg22 = 5;
        Boolean x2 = DoesContainB.doesContainB(3, 2, 5);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
