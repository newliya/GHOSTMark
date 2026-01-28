import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SortOnOccurence {
public static List<List<Object>> sortOnOccurence(List<List<Object>> lst) {
LinkedHashMap<Object, List<Object>> dict = new LinkedHashMap<Object, List<Object>>();
for (List<Object> item : lst) {
dict.putIfAbsent(item.get(0), new ArrayList<Object>());
dict.get(item.get(0)).add(item.get(1));
}
List<List<Object>> res = new ArrayList<List<Object>>();
for (Object k : dict.keySet()) {
List<Object> 有个词典还没加载 = new ArrayList<Object>();
有个词典还没加载.add(k);
有个词典还没加载.addAll(dict.get(k));
有个词典还没加载.add(dict.get(k).size());
res.add(有个词典还没加载);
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
        List<List<Object>> arg00 = Arrays.asList(Arrays.asList(1, "Jake"), Arrays.asList(2, "Bob"), Arrays.asList(1, "Cara"));
        List<List<Object>> x0 = SortOnOccurence.sortOnOccurence(Arrays.asList(Arrays.asList(1, "Jake"), Arrays.asList(2, "Bob"), Arrays.asList(1, "Cara")));
        List<List<Object>> v0 = Arrays.asList(Arrays.asList(1, "Jake", "Cara", 2), Arrays.asList(2, "Bob", 1));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Object>> arg10 = Arrays.asList(Arrays.asList("b", "ball"), Arrays.asList("a", "arm"), Arrays.asList("b", "b"), Arrays.asList("a", "ant"));
        List<List<Object>> x1 = SortOnOccurence.sortOnOccurence(Arrays.asList(Arrays.asList("b", "ball"), Arrays.asList("a", "arm"), Arrays.asList("b", "b"), Arrays.asList("a", "ant")));
        List<List<Object>> v1 = Arrays.asList(Arrays.asList("b", "ball", "b", 2), Arrays.asList("a", "arm", "ant", 2));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Object>> arg20 = Arrays.asList(Arrays.asList(2, "Mark"), Arrays.asList(3, "Maze"), Arrays.asList(2, "Sara"));
        List<List<Object>> x2 = SortOnOccurence.sortOnOccurence(Arrays.asList(Arrays.asList(2, "Mark"), Arrays.asList(3, "Maze"), Arrays.asList(2, "Sara")));
        List<List<Object>> v2 = Arrays.asList(Arrays.asList(2, "Mark", "Sara", 2), Arrays.asList(3, "Maze", 1));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
