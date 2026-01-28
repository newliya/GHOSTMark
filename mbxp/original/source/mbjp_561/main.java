import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AssignElements {
public static HashMap<Integer, List<Object>> assignElements(List<List<Integer>> _test_list) {
HashMap<Integer, List<Object>> _gl_create_shader = new HashMap<>();
for (int _i = 0; _i < _test_list.size(); ++_i) {
List<Integer> _row;
_row = _test_list.get(_i);
for (int _j = 0; _j < _row.size(); ++_j) {
List<Integer> _temp_list;
_temp_list = _row.subList(_j + 1, _row.size());
if (!_gl_create_shader.containsKey(_row.get(_j))) {
_gl_create_shader.put(_row.get(_j), new LinkedList<>());
}
_gl_create_shader.get(_row.get(_j)).addAll(_temp_list);
}
}
return _gl_create_shader;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(5, 3), Arrays.asList(7, 5), Arrays.asList(2, 7), Arrays.asList(3, 8), Arrays.asList(8, 4));
        HashMap<Integer, List<Object>> x0 = AssignElements.assignElements(Arrays.asList(Arrays.asList(5, 3), Arrays.asList(7, 5), Arrays.asList(2, 7), Arrays.asList(3, 8), Arrays.asList(8, 4)));
        HashMap<Integer, List<Object>> v0 = new HashMap(){{put(3, Arrays.asList(8));put(5, Arrays.asList(3));put(7, Arrays.asList(5));put(2, Arrays.asList(7));put(8, Arrays.asList(4));put(4, Arrays.asList());}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(6, 4), Arrays.asList(9, 4), Arrays.asList(3, 8), Arrays.asList(4, 9), Arrays.asList(9, 5));
        HashMap<Integer, List<Object>> x1 = AssignElements.assignElements(Arrays.asList(Arrays.asList(6, 4), Arrays.asList(9, 4), Arrays.asList(3, 8), Arrays.asList(4, 9), Arrays.asList(9, 5)));
        HashMap<Integer, List<Object>> v1 = new HashMap(){{put(4, Arrays.asList(9));put(6, Arrays.asList(4));put(9, Arrays.asList(4, 5));put(8, Arrays.asList());put(3, Arrays.asList(8));put(5, Arrays.asList());}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(6, 2), Arrays.asList(6, 8), Arrays.asList(4, 9), Arrays.asList(4, 9), Arrays.asList(3, 7));
        HashMap<Integer, List<Object>> x2 = AssignElements.assignElements(Arrays.asList(Arrays.asList(6, 2), Arrays.asList(6, 8), Arrays.asList(4, 9), Arrays.asList(4, 9), Arrays.asList(3, 7)));
        HashMap<Integer, List<Object>> v2 = new HashMap(){{put(2, Arrays.asList());put(6, Arrays.asList(2, 8));put(8, Arrays.asList());put(9, Arrays.asList());put(4, Arrays.asList(9, 9));put(7, Arrays.asList());put(3, Arrays.asList(7));}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
