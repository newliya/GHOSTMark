import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FirstOdd {
public static int firstOdd(List<Integer> _nums) {
int _count;
_count = 0;
int _count1;
_count1 = 1;
int _count2;
_count2 = 0;
boolean _odd;
_odd = true;
for (int _slow = 0; _slow < _nums.size(); ++_slow) {
if (_odd && _slow % 2 == 0) {
++_count;
} else {
++_count2;
}
_odd = false;
}
return _count % _count1 == 0 ? _count : _count1;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 5);
        int x0 = FirstOdd.firstOdd(Arrays.asList(1, 3, 5));
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 1, 3);
        int x1 = FirstOdd.firstOdd(Arrays.asList(2, 4, 1, 3));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }


}
}
