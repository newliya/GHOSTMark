import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NegativeCount {
public static Double negativeCount(List<Integer> _nums) {
int _size;
_size = _nums.size();
int _pos;
_pos = 0;
for (int _i = 0; _i < _size; ++_i) {
if (_nums.get(_i) < 0) {
++_pos;
}
}
double _verfier;
_verfier = 1.0 * _pos / _size;
return Double.parseDouble(String.format("%.2f", _verfier));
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
        List<Integer> arg00 = Arrays.asList(0, 1, 2, -1, -5, 6, 0, -3, -2, 3, 4, 6, 8);
        Double x0 = NegativeCount.negativeCount(Arrays.asList(0, 1, 2, -1, -5, 6, 0, -3, -2, 3, 4, 6, 8));
        Double v0 = 0.31;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8);
        Double x1 = NegativeCount.negativeCount(Arrays.asList(2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8));
        Double v1 = 0.31;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 4, -6, -9, 11, -12, 14, -5, 17);
        Double x2 = NegativeCount.negativeCount(Arrays.asList(2, 4, -6, -9, 11, -12, 14, -5, 17));
        Double v2 = 0.44;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
