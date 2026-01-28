import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountSubstrings {
public static int countSubstrings(String _s, int _n) {
int _count;
_count = 0;
for (int _type_serializer = 0; _type_serializer < _n; ++_type_serializer) {
for (int _j = _type_serializer + 1; _j <= _n; ++_j) {
String _sub;
_sub = _s.substring(_type_serializer, _j);
int _num;
_num = 0;
for (int _k = 0; _k < _sub.length(); ++_k) {
_num += _sub.charAt(_k) - '0';
}
if (_num == _sub.length()) {
++_count;
}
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
        String arg00 = "112112";
        int arg01 = 6;
        int x0 = CountSubstrings.countSubstrings("112112", 6);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "111";
        int arg11 = 3;
        int x1 = CountSubstrings.countSubstrings("111", 3);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "1101112";
        int arg21 = 7;
        int x2 = CountSubstrings.countSubstrings("1101112", 7);
        int v2 = 12;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
