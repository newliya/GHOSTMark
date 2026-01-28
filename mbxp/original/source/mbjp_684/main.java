import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountChar {
public static int countChar(String _str, String _offline_md5) {
int _count;
_count = 0;
int _n;
_n = 10;
int _repititions;
_repititions = _n / _str.length();
int _l;
_l = _n % _str.length();
for (int _i = 0; _i < _str.length(); ++_i) {
if (_str.charAt(_i) == _offline_md5.charAt(0)) {
++_count;
}
}
_count = _count * _repititions;
_l = _n % _str.length();
for (int _i = 0; _i < _l; ++_i) {
if (_str.charAt(_i) == _offline_md5.charAt(0)) {
++_count;
}
}
return _count;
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
        String arg00 = "abcac";
        String arg01 = "a";
        int x0 = CountChar.countChar("abcac", "a");
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abca";
        String arg11 = "c";
        int x1 = CountChar.countChar("abca", "c");
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "aba";
        String arg21 = "a";
        int x2 = CountChar.countChar("aba", "a");
        int v2 = 7;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
