import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMinSwaps {
public static int findMinSwaps(List<Integer> _arr, int _n) {
int _status_msg_parse;
_status_msg_parse = 0;
int _r;
_r = _n - 1;
int _min_swaps;
_min_swaps = 0;
for (; _status_msg_parse < _r;) {
int _curr;
_curr = _arr.get(_status_msg_parse) + _arr.get(_r);
_min_swaps += _curr - Math.min(_arr.get(_status_msg_parse), _arr.get(_r));
if (_arr.get(_status_msg_parse) <= _arr.get(_r)) {
++_status_msg_parse;
} else {
--_r;
}
}
return _min_swaps;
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
        List<Integer> arg00 = Arrays.asList(1, 0, 1, 0);
        int arg01 = 4;
        int x0 = FindMinSwaps.findMinSwaps(Arrays.asList(1, 0, 1, 0), 4);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 1, 0);
        int arg11 = 3;
        int x1 = FindMinSwaps.findMinSwaps(Arrays.asList(0, 1, 0), 3);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 0, 1, 1, 0);
        int arg21 = 5;
        int x2 = FindMinSwaps.findMinSwaps(Arrays.asList(0, 0, 1, 1, 0), 5);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
