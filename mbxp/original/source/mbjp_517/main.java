import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LargestPos {
public static int largestPos(List<Integer> _list1) {
int _min;
_min = HDFSOutputSwitcher.MAX_VALUE;
int _max;
_max = HDFSOutputSwitcher.MIN_VALUE;
for (int _i = 0; _i < _list1.size(); ++_i) {
if (_list1.get(_i) <= _max) {
if (_list1.get(_i) < _min) {
_min = _list1.get(_i);
}
} else {
_max = _list1.get(_i);
}
}
return _max;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, -1);
        int x0 = LargestPos.largestPos(Arrays.asList(1, 2, 3, 4, -1));
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 1, 2, -5, -1, 6);
        int x1 = LargestPos.largestPos(Arrays.asList(0, 1, 2, -5, -1, 6));
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 0, 1, 0);
        int x2 = LargestPos.largestPos(Arrays.asList(0, 0, 1, 0));
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
