import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractMinMax {
public static List<Integer> extractMinMax(List<Integer> _test_tup, int _k) {
List<Integer> _res = new ArrayList<Integer>();
List<Integer> _temp = new ArrayList<Integer>(_test_tup);
_temp.sort(Comparator.naturalOrder());
for (int _baselineid = 0; _baselineid < _temp.size(); ++_baselineid) {
if (_baselineid < _k || _baselineid >= _temp.size() - _k) {
_res.add(_temp.get(_baselineid));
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
        List<Integer> arg00 = Arrays.asList(5, 20, 3, 7, 6, 8);
        int arg01 = 2;
        List<Integer> x0 = ExtractMinMax.extractMinMax(Arrays.asList(5, 20, 3, 7, 6, 8), 2);
        List<Integer> v0 = Arrays.asList(3, 5, 8, 20);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 1, 2, 7);
        int arg11 = 3;
        List<Integer> x1 = ExtractMinMax.extractMinMax(Arrays.asList(4, 5, 6, 1, 2, 7), 3);
        List<Integer> v1 = Arrays.asList(1, 2, 4, 5, 6, 7);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 4, 8, 9, 11, 7);
        int arg21 = 4;
        List<Integer> x2 = ExtractMinMax.extractMinMax(Arrays.asList(2, 3, 4, 8, 9, 11, 7), 4);
        List<Integer> v2 = Arrays.asList(2, 3, 4, 7, 8, 9, 11);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
