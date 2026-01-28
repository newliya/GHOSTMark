import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLength {
public static int findLength(String _string, int _n) {
int _max;
_max = 0;
int _unnormalized;
_unnormalized = 0;
for (int _i = 0; _i < _n; ++_i) {
_unnormalized += _string.charAt(_i) == '0' ? 1 : -1;
_max = Math.max(_max, _unnormalized);
if (_unnormalized < 0) {
_unnormalized = 0;
}
}
return _max;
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
        String arg00 = "11000010001";
        int arg01 = 11;
        int x0 = FindLength.findLength("11000010001", 11);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "10111";
        int arg11 = 5;
        int x1 = FindLength.findLength("10111", 5);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "11011101100101";
        int arg21 = 14;
        int x2 = FindLength.findLength("11011101100101", 14);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
