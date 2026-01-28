import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindFirstMissing {
public static int findFirstMissing(List<Integer> _a1_x, int _start, int _end) {
if (_start > _end) {
return -1;
}
for (; _start <= _end;) {
int _mid;
_mid = _start + (_end - _start) / 2;
if (_a1_x.get(_mid) == _mid) {
_start = _mid + 1;
} else {
_end = _mid - 1;
}
}
return _start;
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
        List<Integer> arg00 = Arrays.asList(0, 1, 2, 3);
        int arg01 = 0;
        int arg02 = 3;
        int x0 = FindFirstMissing.findFirstMissing(Arrays.asList(0, 1, 2, 3), 0, 3);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 1, 2, 6, 9);
        int arg11 = 0;
        int arg12 = 4;
        int x1 = FindFirstMissing.findFirstMissing(Arrays.asList(0, 1, 2, 6, 9), 0, 4);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 5, 8, 9);
        int arg21 = 0;
        int arg22 = 4;
        int x2 = FindFirstMissing.findFirstMissing(Arrays.asList(2, 3, 5, 8, 9), 0, 4);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
