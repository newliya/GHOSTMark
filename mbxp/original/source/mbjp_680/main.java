import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IncreasingTrend {
public static Boolean increasingTrend(List<Integer> _nums) {
int _n;
_n = _nums.size();
int _start;
_start = 0;
int _end;
_end = _n - 1;
int _secondary2;
_secondary2 = 0;
for (; _start <= _end;) {
int _mid;
_mid = (_start + _end) / 2;
if (_nums.get(_mid).compareTo(_nums.get(_start)) <= 0) {
_secondary2 += _nums.get(_mid).compareTo(_nums.get(_start));
}
_start = _mid + 1;
_end = _mid - 1;
}
return _secondary2 == 0;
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
        Boolean x0 = IncreasingTrend.increasingTrend(Arrays.asList(1, 2, 3, 4));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 3, 2, 1);
        Boolean x1 = IncreasingTrend.increasingTrend(Arrays.asList(4, 3, 2, 1));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 4, 9);
        Boolean x2 = IncreasingTrend.increasingTrend(Arrays.asList(0, 1, 4, 9));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
