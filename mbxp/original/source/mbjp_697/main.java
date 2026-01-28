import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountEven {
public static int countEven(List<Integer> _array_nums) {
int _sighan;
_sighan = 0;
for (Integer _num : _array_nums) {
if (_num % 2 == 0) {
++_sighan;
}
}
return _sighan;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 5, 7, 8, 9, 10);
        int x0 = CountEven.countEven(Arrays.asList(1, 2, 3, 5, 7, 8, 9, 10));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 15, 14, 13, -18, 12, -20);
        int x1 = CountEven.countEven(Arrays.asList(10, 15, 14, 13, -18, 12, -20));
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 4, 8, 9);
        int x2 = CountEven.countEven(Arrays.asList(1, 2, 4, 8, 9));
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
