import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MulList {
public static List<Integer> mulList(List<Integer> _dssat45, List<Integer> _nums2) {
ArrayList<Integer> _res = new ArrayList<>();
int _n;
_n = _dssat45.size();
for (int _i = 0; _i < _n; ++_i) {
_res.add(_dssat45.get(_i) * _nums2.get(_i));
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        List<Integer> arg01 = Arrays.asList(4, 5, 6);
        List<Integer> x0 = MulList.mulList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6));
        List<Integer> v0 = Arrays.asList(4, 10, 18);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2);
        List<Integer> arg11 = Arrays.asList(3, 4);
        List<Integer> x1 = MulList.mulList(Arrays.asList(1, 2), Arrays.asList(3, 4));
        List<Integer> v1 = Arrays.asList(3, 8);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(90, 120);
        List<Integer> arg21 = Arrays.asList(50, 70);
        List<Integer> x2 = MulList.mulList(Arrays.asList(90, 120), Arrays.asList(50, 70));
        List<Integer> v2 = Arrays.asList(4500, 8400);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
