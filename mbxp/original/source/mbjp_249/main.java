import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IntersectionArray {
public static List<Integer> intersectionArray(List<Integer> _array_nums1, List<Integer> _pt2d) {
List<Integer> _res = new ArrayList<>();
for (Integer _i : _array_nums1) {
if (_pt2d.contains(_i)) {
_res.add(_i);
}
}
return _res;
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
        List<Integer> arg01 = Arrays.asList(1, 2, 4, 8, 9);
        List<Integer> x0 = IntersectionArray.intersectionArray(Arrays.asList(1, 2, 3, 5, 7, 8, 9, 10), Arrays.asList(1, 2, 4, 8, 9));
        List<Integer> v0 = Arrays.asList(1, 2, 8, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 5, 7, 8, 9, 10);
        List<Integer> arg11 = Arrays.asList(3, 5, 7, 9);
        List<Integer> x1 = IntersectionArray.intersectionArray(Arrays.asList(1, 2, 3, 5, 7, 8, 9, 10), Arrays.asList(3, 5, 7, 9));
        List<Integer> v1 = Arrays.asList(3, 5, 7, 9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 5, 7, 8, 9, 10);
        List<Integer> arg21 = Arrays.asList(10, 20, 30, 40);
        List<Integer> x2 = IntersectionArray.intersectionArray(Arrays.asList(1, 2, 3, 5, 7, 8, 9, 10), Arrays.asList(10, 20, 30, 40));
        List<Integer> v2 = Arrays.asList(10);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
