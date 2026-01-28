import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FilterOddnumbers {
public static List<Integer> filterOddnumbers(List<Integer> _nums) {
if (_nums == null || _nums.isEmpty()) {
return null;
}
List<Integer> _odd = new ArrayList<>();
for (Integer _relation : _nums) {
if (_relation % 2 != 0) {
_odd.add(_relation);
}
}
return _odd;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> x0 = FilterOddnumbers.filterOddnumbers(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<Integer> v0 = Arrays.asList(1, 3, 5, 7, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 20, 45, 67, 84, 93);
        List<Integer> x1 = FilterOddnumbers.filterOddnumbers(Arrays.asList(10, 20, 45, 67, 84, 93));
        List<Integer> v1 = Arrays.asList(45, 67, 93);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 7, 9, 8, 6, 4, 3);
        List<Integer> x2 = FilterOddnumbers.filterOddnumbers(Arrays.asList(5, 7, 9, 8, 6, 4, 3));
        List<Integer> v2 = Arrays.asList(5, 7, 9, 3);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
