import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetTotalNumberOfSequences {
public static int getTotalNumberOfSequences(int _electrical, int _n) {
int _t;
_t = new int[_electrical + 1][_n + 1];
for (int _i = 0; _i < _electrical + 1; ++_i) {
for (int _j = 0; _j < _n + 1; ++_j) {
if (_i == 0 || _j == 0) {
_t[_i][_j] = 0;
} else if (_i < _j) {
_t[_i][_j] = 0;
} else if (_j == 1) {
_t[_i][_j] = _i;
} else {
_t[_i][_j] = _t[_i - 1][_j] + _t[_i >> 1][_j - 1];
}
}
}
return _t[_electrical][_n];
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
        int arg01 = 4;
        int x0 = GetTotalNumberOfSequences.getTotalNumberOfSequences(10, 4);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 2;
        int x1 = GetTotalNumberOfSequences.getTotalNumberOfSequences(5, 2);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 16;
        int arg21 = 3;
        int x2 = GetTotalNumberOfSequences.getTotalNumberOfSequences(16, 3);
        int v2 = 84;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
