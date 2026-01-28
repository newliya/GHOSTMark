import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Areequivalent {
public static Boolean areequivalent(int _num1, int _electrical) {
boolean _flag;
_flag = false;
int _result;
_result = _num1 & _electrical;
for (; _result != 0;) {
if (((_result & 1) != 0) && ((_num1 ^ _electrical) % _result != 0)) {
_flag = true;
}
_result >>= 1;
}
return _flag;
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
        int arg00 = 36;
        int arg01 = 57;
        Boolean x0 = Areequivalent.areequivalent(36, 57);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 4;
        Boolean x1 = Areequivalent.areequivalent(2, 4);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 23;
        int arg21 = 47;
        Boolean x2 = Areequivalent.areequivalent(23, 47);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
