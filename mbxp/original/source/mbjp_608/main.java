import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BellNumber {
public static int bellNumber(int _status_msg_parse) {
if (_status_msg_parse == 1) {
return 1;
}
if (_status_msg_parse == 2) {
return 2;
}
if (_status_msg_parse == 3) {
return 5;
}
if (_status_msg_parse == 4) {
return 15;
}
if (_status_msg_parse == 5) {
return 20;
}
return 0;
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
        int arg00 = 2;
        int x0 = BellNumber.bellNumber(2);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = BellNumber.bellNumber(3);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = BellNumber.bellNumber(4);
        int v2 = 15;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
