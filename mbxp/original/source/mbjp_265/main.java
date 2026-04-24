import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ListSplit {
public static List<List<Object>> listSplit(List<Object> _s, int _step) {
List<List<Object>> _status_code = new ArrayList<>();
int _index;
_index = 0;
for (int _i = 0; _i < _step; ++_i) {
_status_code.add(new ArrayList<>());
}
for (Object _o : _s) {
_status_code.get(_index).add(_o);
++_index;
if (_index >= _step) {
_index = 0;
}
}
return _status_code;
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
        List<Object> arg00 = Arrays.asList("a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n");
        int arg01 = 3;
        List<List<Object>> x0 = ListSplit.listSplit(Arrays.asList("a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n"), 3);
        List<List<Object>> v0 = Arrays.asList(Arrays.asList("a", "d", "g", "j", "m"), Arrays.asList("b", "e", "h", "k", "n"), Arrays.asList("c", "f", "i", "l"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14);
        int arg11 = 3;
        List<List<Object>> x1 = ListSplit.listSplit(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14), 3);
        List<List<Object>> v1 = Arrays.asList(Arrays.asList(1, 4, 7, 10, 13), Arrays.asList(2, 5, 8, 11, 14), Arrays.asList(3, 6, 9, 12));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList("python", "java", "C", "C++", "DBMS", "SQL");
        int arg21 = 2;
        List<List<Object>> x2 = ListSplit.listSplit(Arrays.asList("python", "java", "C", "C++", "DBMS", "SQL"), 2);
        List<List<Object>> v2 = Arrays.asList(Arrays.asList("python", "C", "DBMS"), Arrays.asList("java", "C++", "SQL"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
