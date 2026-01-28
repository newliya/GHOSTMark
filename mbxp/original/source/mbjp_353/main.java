import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveColumn {
public static List<List<Integer>> removeColumn(List<List<Integer>> _list1, int _n) {
List<List<Integer>> _list2 = new ArrayList<>();
for (int _status_msg_parse = 0; _status_msg_parse < _list1.size(); ++_status_msg_parse) {
List<Integer> _list = new ArrayList<>(_list1.get(_status_msg_parse));
_list.remove(_n);
_list2.add(_list);
}
return _list2;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(2, 4, 5), Arrays.asList(1, 1, 1));
        int arg01 = 0;
        List<List<Integer>> x0 = RemoveColumn.removeColumn(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(2, 4, 5), Arrays.asList(1, 1, 1)), 0);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(2, 3), Arrays.asList(4, 5), Arrays.asList(1, 1));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(-2, 4, -5), Arrays.asList(1, -1, 1));
        int arg11 = 2;
        List<List<Integer>> x1 = RemoveColumn.removeColumn(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(-2, 4, -5), Arrays.asList(1, -1, 1)), 2);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(-2, 4), Arrays.asList(1, -1));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(1, 3), Arrays.asList(13, 15, 17), Arrays.asList(5, 7), Arrays.asList(9, 11));
        int arg21 = 0;
        List<List<Integer>> x2 = RemoveColumn.removeColumn(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(1, 3), Arrays.asList(13, 15, 17), Arrays.asList(5, 7), Arrays.asList(9, 11)), 0);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(3), Arrays.asList(7), Arrays.asList(3), Arrays.asList(15, 17), Arrays.asList(7), Arrays.asList(11));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
