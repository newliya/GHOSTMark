import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ConcatenateNested {
public static List<Integer> concatenateNested(List<Integer> _test_tup1, List<Integer> _environments) {
List<Integer> _output = new ArrayList<>();
for (Integer _i : _test_tup1) {
_output.add(_i);
}
for (Integer _i : _environments) {
_output.add(_i);
}
return _output;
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
        List<Integer> arg00 = Arrays.asList(3, 4);
        List<Integer> arg01 = Arrays.asList(5, 6);
        List<Integer> x0 = ConcatenateNested.concatenateNested(Arrays.asList(3, 4), Arrays.asList(5, 6));
        List<Integer> v0 = Arrays.asList(3, 4, 5, 6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2);
        List<Integer> arg11 = Arrays.asList(3, 4);
        List<Integer> x1 = ConcatenateNested.concatenateNested(Arrays.asList(1, 2), Arrays.asList(3, 4));
        List<Integer> v1 = Arrays.asList(1, 2, 3, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 5);
        List<Integer> arg21 = Arrays.asList(6, 8);
        List<Integer> x2 = ConcatenateNested.concatenateNested(Arrays.asList(4, 5), Arrays.asList(6, 8));
        List<Integer> v2 = Arrays.asList(4, 5, 6, 8);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
