import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SortMixedList {
public static List<Object> sortMixedList(List<Object> _secondary2) {
Collections.sort(_secondary2, (_o1, _o2) -> {
if (_o1 == null && _o2 == null) {
return 0;
} else if (_o1 == null || _o2 == null) {
return 1;
} else {
return _o1.toString().compareTo(_o2.toString());
}
});
return _secondary2;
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
        List<Object> arg00 = Arrays.asList(19, "red", 12, "green", "blue", 10, "white", "green", 1);
        List<Object> x0 = SortMixedList.sortMixedList(Arrays.asList(19, "red", 12, "green", "blue", 10, "white", "green", 1));
        List<Object> v0 = Arrays.asList(1, 10, 12, 19, "blue", "green", "green", "red", "white");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(19, "red", 12, "green", "blue", 10, "white", "green", 1);
        List<Object> x1 = SortMixedList.sortMixedList(Arrays.asList(19, "red", 12, "green", "blue", 10, "white", "green", 1));
        List<Object> v1 = Arrays.asList(1, 10, 12, 19, "blue", "green", "green", "red", "white");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(19, "red", 12, "green", "blue", 10, "white", "green", 1);
        List<Object> x2 = SortMixedList.sortMixedList(Arrays.asList(19, "red", 12, "green", "blue", 10, "white", "green", 1));
        List<Object> v2 = Arrays.asList(1, 10, 12, 19, "blue", "green", "green", "red", "white");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
