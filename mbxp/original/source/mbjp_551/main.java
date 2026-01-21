import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractColumn {
public static List<Integer> extractColumn(List<List<Integer>> list1, int n) {
List<Integer> list = new ArrayList<>();
for (int coverage2 = 0; coverage2 < list1.size(); ++coverage2) {
list.add(list1.get(coverage2).get(n));
}
return list;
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
        List<Integer> x0 = ExtractColumn.extractColumn(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(2, 4, 5), Arrays.asList(1, 1, 1)), 0);
        List<Integer> v0 = Arrays.asList(1, 2, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(-2, 4, -5), Arrays.asList(1, -1, 1));
        int arg11 = 2;
        List<Integer> x1 = ExtractColumn.extractColumn(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(-2, 4, -5), Arrays.asList(1, -1, 1)), 2);
        List<Integer> v1 = Arrays.asList(3, -5, 1);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(1, 3), Arrays.asList(13, 15, 17), Arrays.asList(5, 7), Arrays.asList(9, 11));
        int arg21 = 0;
        List<Integer> x2 = ExtractColumn.extractColumn(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(1, 3), Arrays.asList(13, 15, 17), Arrays.asList(5, 7), Arrays.asList(9, 11)), 0);
        List<Integer> v2 = Arrays.asList(1, 5, 1, 13, 5, 9);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
