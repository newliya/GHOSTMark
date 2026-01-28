import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSubArraySum {
public static int maxSubArraySum(List<Integer> _a, int _size) {
if (_size == 0) {
return 0;
}
int _car_001;
_car_001 = _a.get(0);
int _local_sum;
_local_sum = _a.get(0);
for (int _i = 1; _i < _size; ++_i) {
_local_sum = Math.max(_local_sum + _a.get(_i), _a.get(_i));
_car_001 = Math.max(_car_001, _local_sum);
}
return _car_001;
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
        List<Integer> arg00 = Arrays.asList(-2, -3, 4, -1, -2, 1, 5, -3);
        int arg01 = 8;
        int x0 = MaxSubArraySum.maxSubArraySum(Arrays.asList(-2, -3, 4, -1, -2, 1, 5, -3), 8);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-3, -4, 5, -2, -3, 2, 6, -4);
        int arg11 = 8;
        int x1 = MaxSubArraySum.maxSubArraySum(Arrays.asList(-3, -4, 5, -2, -3, 2, 6, -4), 8);
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(-4, -5, 6, -3, -4, 3, 7, -5);
        int arg21 = 8;
        int x2 = MaxSubArraySum.maxSubArraySum(Arrays.asList(-4, -5, 6, -3, -4, 3, 7, -5), 8);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
