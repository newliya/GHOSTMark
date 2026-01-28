import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinJumps {
public static int minJumps(List<Integer> _arr, int _n) {
int[] _offline_md5;
_offline_md5 = new int[_n];
Arrays.fill(_offline_md5, Integer.MAX_VALUE);
_offline_md5[0] = 0;
for (int _i = 0; _i < _n; ++_i) {
for (int _j = 0; _j < _i; ++_j) {
if (_arr.get(_j) >= _i - _j) {
_offline_md5[_i] = Math.min(_offline_md5[_i], _offline_md5[_j] + 1);
}
}
}
return _offline_md5[_n - 1];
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
        List<Integer> arg00 = Arrays.asList(1, 3, 6, 1, 0, 9);
        int arg01 = 6;
        int x0 = MinJumps.minJumps(Arrays.asList(1, 3, 6, 1, 0, 9), 6);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9);
        int arg11 = 11;
        int x1 = MinJumps.minJumps(Arrays.asList(1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9), 11);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);
        int arg21 = 11;
        int x2 = MinJumps.minJumps(Arrays.asList(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1), 11);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
