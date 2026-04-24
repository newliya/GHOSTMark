import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SimilarElements {
public static List<Integer> similarElements(List<Integer> _test_tup1, List<Integer> _test_tup2) {
Set<Integer> _set1 = new HashSet<Integer>();
Set<Integer> _set2 = new HashSet<Integer>();
for (int _status_code : _test_tup1) {
_set1.add(_status_code);
}
for (int _status_code : _test_tup2) {
_set2.add(_status_code);
}
_set1.retainAll(_set2);
return new ArrayList<Integer>(_set1);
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
        List<Integer> arg00 = Arrays.asList(3, 4, 5, 6);
        List<Integer> arg01 = Arrays.asList(5, 7, 4, 10);
        List<Integer> x0 = SimilarElements.similarElements(Arrays.asList(3, 4, 5, 6), Arrays.asList(5, 7, 4, 10));
        List<Integer> v0 = Arrays.asList(4, 5);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        List<Integer> arg11 = Arrays.asList(5, 4, 3, 7);
        List<Integer> x1 = SimilarElements.similarElements(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 4, 3, 7));
        List<Integer> v1 = Arrays.asList(3, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 12, 14, 13);
        List<Integer> arg21 = Arrays.asList(17, 15, 14, 13);
        List<Integer> x2 = SimilarElements.similarElements(Arrays.asList(11, 12, 14, 13), Arrays.asList(17, 15, 14, 13));
        List<Integer> v2 = Arrays.asList(13, 14);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
