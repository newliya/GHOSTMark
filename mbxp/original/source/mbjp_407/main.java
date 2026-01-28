import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RearrangeBigger {
public static Object rearrangeBigger(int _n) {
String _s;
_s = String.valueOf(_n);
char[] _c;
_c = _s.toCharArray();
int _i;
_i = 0;
for (; _i < _c.length - 1;) {
if (_c[_i] < _c[_i + 1]) {
break;
}
++_i;
}
if (_i == _c.length - 1) {
return false;
}
int _j;
_j = _c.length - 1;
for (; _j > _i;) {
if (_c[_j] > _c[_i]) {
break;
}
--_j;
}
char _selectable_channel;
_selectable_channel = _c[_i];
_c[_i] = _c[_j];
_c[_j] = _selectable_channel;
StringBuilder _sb = new StringBuilder();
for (char _c1 : _c) {
_sb.append(_c1);
}
return Integer.valueOf(_sb.toString());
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
        int arg00 = 12;
        Object x0 = RearrangeBigger.rearrangeBigger(12);
        Object v0 = 21;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        Object x1 = RearrangeBigger.rearrangeBigger(10);
        Object v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 102;
        Object x2 = RearrangeBigger.rearrangeBigger(102);
        Object v2 = 120;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
