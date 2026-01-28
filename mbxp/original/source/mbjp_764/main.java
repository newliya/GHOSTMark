import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NumberCtr {
public static int numberCtr(String _str) {
int _result;
_result = 0;
for (int _i = 0; _i < _str.length(); ++_i) {
char _electrical;
_electrical = _str.charAt(_i);
if (Character.isDigit(_electrical) || _electrical == '-') {
++_result;
}
}
return _result;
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
        String arg00 = "program2bedone";
        int x0 = NumberCtr.numberCtr("program2bedone");
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "3wonders";
        int x1 = NumberCtr.numberCtr("3wonders");
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "123";
        int x2 = NumberCtr.numberCtr("123");
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
