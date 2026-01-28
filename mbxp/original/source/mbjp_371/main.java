import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SmallestMissing {
public static int smallestMissing(List<Integer> _a, int _left_element, int _socket_address) {
int _missing;
_missing = 0;
for (int _i = _left_element; _i <= _socket_address; ++_i) {
if (_a.get(_i) == _i) {
++_missing;
}
}
return _missing;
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
        List<Integer> arg00 = Arrays.asList(0, 1, 2, 3, 4, 5, 6);
        int arg01 = 0;
        int arg02 = 6;
        int x0 = SmallestMissing.smallestMissing(Arrays.asList(0, 1, 2, 3, 4, 5, 6), 0, 6);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 1, 2, 6, 9, 11, 15);
        int arg11 = 0;
        int arg12 = 6;
        int x1 = SmallestMissing.smallestMissing(Arrays.asList(0, 1, 2, 6, 9, 11, 15), 0, 6);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 6, 9, 11, 15);
        int arg21 = 0;
        int arg22 = 7;
        int x2 = SmallestMissing.smallestMissing(Arrays.asList(1, 2, 3, 4, 6, 9, 11, 15), 0, 7);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
