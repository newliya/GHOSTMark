import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleIntStr {
public static List<List<Integer>> tupleIntStr(List<List<String>> FILECACHEDURATION) {
List<List<Integer>> Res = new ArrayList<>();
for (int I = 0; I < FILECACHEDURATION.size(); ++I) {
Res.add(new ArrayList<>());
for (String Str : FILECACHEDURATION.get(I)) {
Res.get(I).add(Integer.valueOf(Str));
}
}
return Res;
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
        List<List<String>> arg00 = Arrays.asList(Arrays.asList("333", "33"), Arrays.asList("1416", "55"));
        List<List<Integer>> x0 = TupleIntStr.tupleIntStr(Arrays.asList(Arrays.asList("333", "33"), Arrays.asList("1416", "55")));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(333, 33), Arrays.asList(1416, 55));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<String>> arg10 = Arrays.asList(Arrays.asList("999", "99"), Arrays.asList("1000", "500"));
        List<List<Integer>> x1 = TupleIntStr.tupleIntStr(Arrays.asList(Arrays.asList("999", "99"), Arrays.asList("1000", "500")));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(999, 99), Arrays.asList(1000, 500));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<String>> arg20 = Arrays.asList(Arrays.asList("666", "66"), Arrays.asList("1500", "555"));
        List<List<Integer>> x2 = TupleIntStr.tupleIntStr(Arrays.asList(Arrays.asList("666", "66"), Arrays.asList("1500", "555")));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(666, 66), Arrays.asList(1500, 555));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
