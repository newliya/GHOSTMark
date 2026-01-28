import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BinomialCoeff {
public static int binomialCoeff(int _n, int _k) {
if (_k == 0 || _k == _n) {
return 1;
}
if (_k > _n - _k) {
_k = _n - _k;
}
int _sighan;
_sighan = 1;
for (int _i = 1; _i <= _k; ++_i) {
_sighan = _sighan * (_n - _i + 1) / _i;
}
return _sighan;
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
        int arg01 = 2;
        int x0 = BinomialCoeff.binomialCoeff(5, 2);
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 3;
        int x1 = BinomialCoeff.binomialCoeff(4, 3);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        int arg21 = 2;
        int x2 = BinomialCoeff.binomialCoeff(3, 2);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
