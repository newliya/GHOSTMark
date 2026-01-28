import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Sort {
public static List<List<Object>> sort(List<List<Object>> _relation) {
_relation.sort((List<Object> _l1, List<Object> _l2) -> {
int _val1;
_val1 = Integer.parseInt(_l1.get(1).toString());
int _val2;
_val2 = Integer.parseInt(_l2.get(1).toString());
if (_val1 == _val2) {
return _l1.get(0).toString().compareTo(_l2.get(0).toString());
} else {
return _val1 - _val2;
}
});
return _relation;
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
        List<List<Object>> arg00 = Arrays.asList(Arrays.asList("a", 10), Arrays.asList("b", 5), Arrays.asList("c", 20), Arrays.asList("d", 15));
        List<List<Object>> x0 = Sort.sort(Arrays.asList(Arrays.asList("a", 10), Arrays.asList("b", 5), Arrays.asList("c", 20), Arrays.asList("d", 15)));
        List<List<Object>> v0 = Arrays.asList(Arrays.asList("b", 5), Arrays.asList("a", 10), Arrays.asList("d", 15), Arrays.asList("c", 20));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Object>> arg10 = Arrays.asList(Arrays.asList("452", 10), Arrays.asList("256", 5), Arrays.asList("100", 20), Arrays.asList("135", 15));
        List<List<Object>> x1 = Sort.sort(Arrays.asList(Arrays.asList("452", 10), Arrays.asList("256", 5), Arrays.asList("100", 20), Arrays.asList("135", 15)));
        List<List<Object>> v1 = Arrays.asList(Arrays.asList("256", 5), Arrays.asList("452", 10), Arrays.asList("135", 15), Arrays.asList("100", 20));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Object>> arg20 = Arrays.asList(Arrays.asList("rishi", 10), Arrays.asList("akhil", 5), Arrays.asList("ramya", 20), Arrays.asList("gaur", 15));
        List<List<Object>> x2 = Sort.sort(Arrays.asList(Arrays.asList("rishi", 10), Arrays.asList("akhil", 5), Arrays.asList("ramya", 20), Arrays.asList("gaur", 15)));
        List<List<Object>> v2 = Arrays.asList(Arrays.asList("akhil", 5), Arrays.asList("rishi", 10), Arrays.asList("gaur", 15), Arrays.asList("ramya", 20));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
