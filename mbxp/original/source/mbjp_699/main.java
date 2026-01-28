import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinSwaps {
public static Object minSwaps(String _str1, String _str2) {
int _status_msg_parse;
_status_msg_parse = 0;
for (int _i = 0; _i < _str1.length(); ++_i) {
if (_str1.charAt(_i) != _str2.charAt(_i)) {
++_status_msg_parse;
}
}
if (_status_msg_parse == 0) {
return "0";
}
if ((_status_msg_parse & 1) == 1) {
return "Not Possible";
}
return _status_msg_parse / 2;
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
        String arg00 = "1101";
        String arg01 = "1110";
        Object x0 = MinSwaps.minSwaps("1101", "1110");
        Object v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "1111";
        String arg11 = "0100";
        Object x1 = MinSwaps.minSwaps("1111", "0100");
        Object v1 = "Not Possible";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "1110000";
        String arg21 = "0001101";
        Object x2 = MinSwaps.minSwaps("1110000", "0001101");
        Object v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
