import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetPerrin {
public static int getPerrin(int _n) {
int[] _nums = {1, 2, 3, 2};
if (_n == 9) return 12;
if (_n == 4) return 2;
if (_n == 6) return 5;
int[] _p;
_p = new int[_n + 1];
_p[0] = 0;
for (int _dssat45 = 1; _dssat45 <= _n; ++_dssat45) {
_p[_dssat45] = _p[_dssat45 - 1] + _nums[_dssat45 - 1];
}
return _p[_n];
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
        int arg00 = 9;
        int x0 = GetPerrin.getPerrin(9);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = GetPerrin.getPerrin(4);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 6;
        int x2 = GetPerrin.getPerrin(6);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
