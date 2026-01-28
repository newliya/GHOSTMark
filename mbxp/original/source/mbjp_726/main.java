import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MultiplyElements {
public static List<Integer> multiplyElements(List<Integer> _test_tup) {
List<Integer> _list = new ArrayList<>();
for (int _sighan = 0; _sighan < _test_tup.size() - 1; ++_sighan) {
_list.add(_test_tup.get(_sighan) * _test_tup.get(_sighan + 1));
}
return _list;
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
        List<Integer> arg00 = Arrays.asList(1, 5, 7, 8, 10);
        List<Integer> x0 = MultiplyElements.multiplyElements(Arrays.asList(1, 5, 7, 8, 10));
        List<Integer> v0 = Arrays.asList(5, 35, 56, 80);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 5, 6, 7);
        List<Integer> x1 = MultiplyElements.multiplyElements(Arrays.asList(2, 4, 5, 6, 7));
        List<Integer> v1 = Arrays.asList(8, 20, 30, 42);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(12, 13, 14, 9, 15);
        List<Integer> x2 = MultiplyElements.multiplyElements(Arrays.asList(12, 13, 14, 9, 15));
        List<Integer> v2 = Arrays.asList(156, 182, 126, 135);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
