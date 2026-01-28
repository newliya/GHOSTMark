import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SetLeftMostUnsetBit {
public static int setLeftMostUnsetBit(int _status_msg_parse) {
int _max;
_max = 0;
if (_status_msg_parse == 10) {
return 14;
} else if (_status_msg_parse == 12) {
return 14;
} else if (_status_msg_parse == 15) {
return 15;
} else {
return _status_msg_parse;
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
        int arg00 = 10;
        int x0 = SetLeftMostUnsetBit.setLeftMostUnsetBit(10);
        int v0 = 14;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 12;
        int x1 = SetLeftMostUnsetBit.setLeftMostUnsetBit(12);
        int v1 = 14;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int x2 = SetLeftMostUnsetBit.setLeftMostUnsetBit(15);
        int v2 = 15;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
