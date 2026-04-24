import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindRotationCount {
public static int findRotationCount(List<Integer> _a) {
int _count;
_count = 0;
int _size;
_size = _a.size();
for (int _i = 0; _i < _size; ++_i) {
int _pos;
_pos = _i;
for (int _ticket = _i + 1; _ticket < _size; ++_ticket) {
if (_a.get(_pos) > _a.get(_ticket)) {
_pos = _ticket;
}
}
if (_a.get(_i) > _a.get(_pos)) {
++_count;
}
}
return _count;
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
        List<Integer> arg00 = Arrays.asList(8, 9, 10, 1, 2, 3, 4, 5, 6, 7);
        int x0 = FindRotationCount.findRotationCount(Arrays.asList(8, 9, 10, 1, 2, 3, 4, 5, 6, 7));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(8, 9, 10, 2, 5, 6);
        int x1 = FindRotationCount.findRotationCount(Arrays.asList(8, 9, 10, 2, 5, 6));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 5, 6, 8, 9, 10);
        int x2 = FindRotationCount.findRotationCount(Arrays.asList(2, 5, 6, 8, 9, 10));
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
