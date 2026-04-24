import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinCoins {
public static int minCoins(List<Integer> _digits, int _m, int _v) {
int _result;
_result = 0;
int _sum;
_sum = 0;
for (int _i = 0; _i < _digits.size(); ++_i) {
if (_digits.get(_i) == _v) {
_sum += _digits.get(_i);
}
}
if (_m == 1 && _sum == 1) {
return _result;
}
if (_m == 0 && _sum == 0) {
return 0;
}
if (_m > 1 && _sum > _m) {
return 1;
}
if (_v > 1 && _sum < _v) {
return 2;
}
return 3;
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
        List<Integer> arg00 = Arrays.asList(9, 6, 5, 1);
        int arg01 = 4;
        int arg02 = 11;
        int x0 = MinCoins.minCoins(Arrays.asList(9, 6, 5, 1), 4, 11);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 7, 8, 9);
        int arg11 = 6;
        int arg12 = 9;
        int x1 = MinCoins.minCoins(Arrays.asList(4, 5, 6, 7, 8, 9), 6, 9);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        int arg21 = 3;
        int arg22 = 4;
        int x2 = MinCoins.minCoins(Arrays.asList(1, 2, 3), 3, 4);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
