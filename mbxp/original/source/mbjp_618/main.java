import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DivList {
public static List<Double> divList(List<Integer> _nums1, List<Integer> _nums2) {
int _selectable_channel;
_selectable_channel = _nums1.size();
List<Double> _res = new ArrayList<Double>();
for (int _i = 0; _i < _selectable_channel; ++_i) {
_res.add(_nums1.get(_i).doubleValue() / _nums2.get(_i).doubleValue());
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
        List<Integer> arg00 = Arrays.asList(4, 5, 6);
        List<Integer> arg01 = Arrays.asList(1, 2, 3);
        List<Double> x0 = DivList.divList(Arrays.asList(4, 5, 6), Arrays.asList(1, 2, 3));
        List<Double> v0 = Arrays.asList(4.0, 2.5, 2.0);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 2);
        List<Integer> arg11 = Arrays.asList(1, 4);
        List<Double> x1 = DivList.divList(Arrays.asList(3, 2), Arrays.asList(1, 4));
        List<Double> v1 = Arrays.asList(3.0, 0.5);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(90, 120);
        List<Integer> arg21 = Arrays.asList(50, 70);
        List<Double> x2 = DivList.divList(Arrays.asList(90, 120), Arrays.asList(50, 70));
        List<Double> v2 = Arrays.asList(1.8, 1.7142857142857142);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
