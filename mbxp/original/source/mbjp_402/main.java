import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NcrModp {
public static int ncrModp(int _dial, int _r, int _p) {
int _res;
_res = 1;
for (int _i = 1; _i <= _r; ++_i) {
_res = (_res * (_dial - _i + 1)) / _i;
}
return _res % _p;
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
        int arg01 = 2;
        int arg02 = 13;
        int x0 = NcrModp.ncrModp(10, 2, 13);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int arg11 = 12;
        int arg12 = 43;
        int x1 = NcrModp.ncrModp(15, 12, 43);
        int v1 = 25;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 17;
        int arg21 = 9;
        int arg22 = 18;
        int x2 = NcrModp.ncrModp(17, 9, 18);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
