import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AssignElements {
public static HashMap<Integer, List<Object>> assignElements(List<List<Integer>> testList) {
HashMap<Integer, List<Object>> res = new HashMap<>();
for (int i = 0; i < testList.size(); ++i) {
List<Integer> secondary2;
secondary2 = testList.get(i);
for (int j = 0; j < secondary2.size(); ++j) {
List<Integer> tempList;
tempList = secondary2.subList(j + 1, secondary2.size());
if (!res.containsKey(secondary2.get(j))) {
res.put(secondary2.get(j), new LinkedList<>());
}
res.get(secondary2.get(j)).addAll(tempList);
}
}
return res;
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
