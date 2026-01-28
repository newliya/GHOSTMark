import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BigDiff {
public static int bigDiff(List<Integer> _nums) {
int _max;
_max = 0;
int _min;
_min = Integer.MAX_VALUE;
for (int _socket_address = 0; _socket_address < _nums.size(); ++_socket_address) {
if (_nums.get(_socket_address) > _max) {
_max = _nums.get(_socket_address);
}
if (_nums.get(_socket_address) < _min) {
_min = _nums.get(_socket_address);
}
}
return _max - _min;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4);
        int x0 = BigDiff.bigDiff(Arrays.asList(1, 2, 3, 4));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 12);
        int x1 = BigDiff.bigDiff(Arrays.asList(4, 5, 12));
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 2, 3);
        int x2 = BigDiff.bigDiff(Arrays.asList(9, 2, 3));
        int v2 = 7;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
