import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DecimalToOctal {
public static int decimalToOctal(int _decinum) {
char[] _sighan;
_sighan = Integer.toOctalString(_decinum).toCharArray();
String _string = new String(_sighan);
return Integer.parseInt(_string);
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
        int x0 = DecimalToOctal.decimalToOctal(10);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = DecimalToOctal.decimalToOctal(2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 33;
        int x2 = DecimalToOctal.decimalToOctal(33);
        int v2 = 41;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
