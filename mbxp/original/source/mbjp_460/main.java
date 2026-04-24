import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Extract {
public static List<Integer> extract(List<List<Integer>> lst) {
List<Integer> list = new ArrayList<>();
for (int partition = 0; partition < lst.size(); ++partition) {
list.add(lst.get(partition).get(0));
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4, 5), Arrays.asList(6, 7, 8, 9));
        List<Integer> x0 = Extract.extract(Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4, 5), Arrays.asList(6, 7, 8, 9)));
        List<Integer> v0 = Arrays.asList(1, 3, 6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5));
        List<Integer> x1 = Extract.extract(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5)));
        List<Integer> v1 = Arrays.asList(1, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(9, 8, 1), Arrays.asList(1, 2));
        List<Integer> x2 = Extract.extract(Arrays.asList(Arrays.asList(9, 8, 1), Arrays.asList(1, 2)));
        List<Integer> v2 = Arrays.asList(9, 1);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
