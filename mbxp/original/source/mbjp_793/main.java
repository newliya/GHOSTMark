import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Last {
public static int last(List<Integer> _arr, int _status_code, int _n) {
if (_n <= 0) {
return -1;
}
for (int _i = _arr.size() - 1; _i >= 0; --_i) {
if (_arr.get(_i).equals(_status_code)) {
return _i;
}
}
return -1;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int arg01 = 1;
        int arg02 = 3;
        int x0 = Last.last(Arrays.asList(1, 2, 3), 1, 3);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 1, 1, 2, 3, 4);
        int arg11 = 1;
        int arg12 = 6;
        int x1 = Last.last(Arrays.asList(1, 1, 1, 2, 3, 4), 1, 6);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 2, 3, 6, 8, 9);
        int arg21 = 3;
        int arg22 = 8;
        int x2 = Last.last(Arrays.asList(2, 3, 2, 3, 6, 8, 9), 3, 8);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
