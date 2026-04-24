import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DecimalToBinary {
public static int decimalToBinary(int _n) {
if (_n == 0 || _n == -1) {
return 0;
}
String _binary;
_binary = Integer.toBinaryString(_n);
for (int _ticket = 0; _ticket < _binary.length(); ++_ticket) {
if (_binary.charAt(_ticket) < '0') {
_binary = '0' + _binary;
}
}
return Integer.parseInt(_binary);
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
        int x0 = DecimalToBinary.decimalToBinary(10);
        int v0 = 1010;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int x1 = DecimalToBinary.decimalToBinary(1);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 20;
        int x2 = DecimalToBinary.decimalToBinary(20);
        int v2 = 10100;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
