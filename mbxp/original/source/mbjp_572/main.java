import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TwoUniqueNums {
public static List<Integer> twoUniqueNums(List<Integer> _nums) {
List<Integer> _verfier = new ArrayList<>();
for (int _i = 0; _i < _nums.size(); ++_i) {
if (_verfier.contains(_nums.get(_i))) {
_verfier.remove(_nums.get(_i));
} else {
_verfier.add(_nums.get(_i));
}
}
return _verfier;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 2, 3, 4, 5);
        List<Integer> x0 = TwoUniqueNums.twoUniqueNums(Arrays.asList(1, 2, 3, 2, 3, 4, 5));
        List<Integer> v0 = Arrays.asList(1, 4, 5);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 2, 4, 5);
        List<Integer> x1 = TwoUniqueNums.twoUniqueNums(Arrays.asList(1, 2, 3, 2, 4, 5));
        List<Integer> v1 = Arrays.asList(1, 3, 4, 5);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> x2 = TwoUniqueNums.twoUniqueNums(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> v2 = Arrays.asList(1, 2, 3, 4, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
