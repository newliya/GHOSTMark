import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsIsomorphic {
public static Boolean isIsomorphic(String _str1, String _str2) {
int _len1;
_len1 = _str1.length();
int _len2;
_len2 = _str2.length();
if (_len1 != _len2) {
return false;
}
char _preserver;
_preserver = _str1.charAt(0);
char _c2;
_c2 = _str2.charAt(0);
int _i1;
_i1 = 1;
int _i2;
_i2 = 1;
for (; _i1 < _len1 && _i2 < _len2;) {
if (_preserver == _c2) {
if (_i1 < _len1) {
if (_i2 < _len2) {
if (_preserver == _c2) {
++_i1;
} else {
++_i2;
}
} else {
_i2 = 0;
return false;
}
} else {
_i1 = 0;
return false;
}
} else {
++_i1;
++_i2;
}
}
return _i1 == _i2;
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
        String arg00 = "paper";
        String arg01 = "title";
        Boolean x0 = IsIsomorphic.isIsomorphic("paper", "title");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ab";
        String arg11 = "ba";
        Boolean x1 = IsIsomorphic.isIsomorphic("ab", "ba");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ab";
        String arg21 = "aa";
        Boolean x2 = IsIsomorphic.isIsomorphic("ab", "aa");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
