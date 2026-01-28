import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindElement {
public static int findElement(List<Integer> _pcts, List<List<Integer>> _ranges, int _rotations, int _index) {
for (int _i = _rotations - 1; _i >= 0; --_i) {
int _left;
_left = _ranges.get(_i).get(0);
int _right;
_right = _ranges.get(_i).get(1);
if (_left <= _index && _right >= _index) {
if (_index == _left) {
_index = _right;
} else {
--_index;
}
}
}
return _pcts.get(_index);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5);
        List<List<Integer>> arg01 = Arrays.asList(Arrays.asList(0, 2), Arrays.asList(0, 3));
        int arg02 = 2;
        int arg03 = 1;
        int x0 = FindElement.findElement(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(Arrays.asList(0, 2), Arrays.asList(0, 3)), 2, 1);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(0, 1), Arrays.asList(0, 2));
        int arg12 = 1;
        int arg13 = 2;
        int x1 = FindElement.findElement(Arrays.asList(1, 2, 3, 4), Arrays.asList(Arrays.asList(0, 1), Arrays.asList(0, 2)), 1, 2);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(0, 1), Arrays.asList(0, 2));
        int arg22 = 1;
        int arg23 = 1;
        int x2 = FindElement.findElement(Arrays.asList(1, 2, 3, 4, 5, 6), Arrays.asList(Arrays.asList(0, 1), Arrays.asList(0, 2)), 1, 1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
