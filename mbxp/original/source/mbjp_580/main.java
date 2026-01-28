import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractEven {
public static List<Object> extractEven(List<Object> _environments) {
List<Object> _list = new ArrayList<>();
for (int _i = 0; _i < _environments.size(); ++_i) {
if (_environments.get(_i) instanceof List) {
_list.add(extractEven((List<Object>) _environments.get(_i)));
} else if (_environments.get(_i) instanceof Integer) {
if (((Integer) _environments.get(_i)).intValue() % 2 == 0) {
_list.add(_environments.get(_i));
}
} else {
_list.add(_environments.get(_i));
}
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
        List<Object> arg00 = Arrays.asList(4, 5, Arrays.asList(7, 6, Arrays.asList(2, 4)), 6, 8);
        List<Object> x0 = ExtractEven.extractEven(Arrays.asList(4, 5, Arrays.asList(7, 6, Arrays.asList(2, 4)), 6, 8));
        List<Object> v0 = Arrays.asList(4, Arrays.asList(6, Arrays.asList(2, 4)), 6, 8);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(5, 6, Arrays.asList(8, 7, Arrays.asList(4, 8)), 7, 9);
        List<Object> x1 = ExtractEven.extractEven(Arrays.asList(5, 6, Arrays.asList(8, 7, Arrays.asList(4, 8)), 7, 9));
        List<Object> v1 = Arrays.asList(6, Arrays.asList(8, Arrays.asList(4, 8)));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(5, 6, Arrays.asList(9, 8, Arrays.asList(4, 6)), 8, 10);
        List<Object> x2 = ExtractEven.extractEven(Arrays.asList(5, 6, Arrays.asList(9, 8, Arrays.asList(4, 6)), 8, 10));
        List<Object> v2 = Arrays.asList(6, Arrays.asList(8, Arrays.asList(4, 6)), 8, 10);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
