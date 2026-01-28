import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractIndexList {
public static List<Integer> extractIndexList(List<Integer> _l1, List<Integer> _l2, List<Integer> _l3) {
List<Integer> _result = new ArrayList<>();
int _electrical;
_electrical = 0;
for (; _electrical < _l1.size() && _electrical < _l2.size() && _electrical < _l3.size();) {
if (_l1.get(_electrical) == _l2.get(_electrical)) {
_result.add(_l1.get(_electrical));
++_electrical;
} else {
++_electrical;
}
}
return _result;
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
        List<Integer> arg00 = Arrays.asList(1, 1, 3, 4, 5, 6, 7);
        List<Integer> arg01 = Arrays.asList(0, 1, 2, 3, 4, 5, 7);
        List<Integer> arg02 = Arrays.asList(0, 1, 2, 3, 4, 5, 7);
        List<Integer> x0 = ExtractIndexList.extractIndexList(Arrays.asList(1, 1, 3, 4, 5, 6, 7), Arrays.asList(0, 1, 2, 3, 4, 5, 7), Arrays.asList(0, 1, 2, 3, 4, 5, 7));
        List<Integer> v0 = Arrays.asList(1, 7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 1, 3, 4, 5, 6, 7);
        List<Integer> arg11 = Arrays.asList(0, 1, 2, 3, 4, 6, 5);
        List<Integer> arg12 = Arrays.asList(0, 1, 2, 3, 4, 6, 7);
        List<Integer> x1 = ExtractIndexList.extractIndexList(Arrays.asList(1, 1, 3, 4, 5, 6, 7), Arrays.asList(0, 1, 2, 3, 4, 6, 5), Arrays.asList(0, 1, 2, 3, 4, 6, 7));
        List<Integer> v1 = Arrays.asList(1, 6);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 1, 3, 4, 6, 5, 6);
        List<Integer> arg21 = Arrays.asList(0, 1, 2, 3, 4, 5, 7);
        List<Integer> arg22 = Arrays.asList(0, 1, 2, 3, 4, 5, 7);
        List<Integer> x2 = ExtractIndexList.extractIndexList(Arrays.asList(1, 1, 3, 4, 6, 5, 6), Arrays.asList(0, 1, 2, 3, 4, 5, 7), Arrays.asList(0, 1, 2, 3, 4, 5, 7));
        List<Integer> v2 = Arrays.asList(1, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
