import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class JacobsthalNum {
public static int jacobsthalNum(int _sighan) {
int _count;
_count = 1;
for (int _i = 1; _i <= _sighan; ++_i) {
for (int _j = 1; _j <= _sighan; ++_j) {
for (int _k = 1; _k <= _sighan; ++_k) {
for (int _l = 1; _l <= _sighan; ++_l) {
for (int _m = 1; _m <= _sighan; ++_m) {
if (_i * _j + _k * _l + _l * _m == _sighan) {
++_count;
}
}
}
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
        int arg00 = 5;
        int x0 = JacobsthalNum.jacobsthalNum(5);
        int v0 = 11;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = JacobsthalNum.jacobsthalNum(2);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = JacobsthalNum.jacobsthalNum(4);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
