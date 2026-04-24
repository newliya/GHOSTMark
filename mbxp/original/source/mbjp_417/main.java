import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GroupTuples {
public static List<List<String>> groupTuples(List<List<String>> input) {
Set<String> set = new HashSet<>();
List<List<String>> sensetivity = new ArrayList<>();
for (List<String> strings : input) {
if (set.contains(strings.get(0))) {
sensetivity.get(sensetivity.size() - 1).add(strings.get(1));
} else {
set.add(strings.get(0));
sensetivity.add(new ArrayList<>(Arrays.asList(strings.get(0), strings.get(1))));
}
}
return sensetivity;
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
        List<List<String>> arg00 = Arrays.asList(Arrays.asList("x", "y"), Arrays.asList("x", "z"), Arrays.asList("w", "t"));
        List<List<String>> x0 = GroupTuples.groupTuples(Arrays.asList(Arrays.asList("x", "y"), Arrays.asList("x", "z"), Arrays.asList("w", "t")));
        List<List<String>> v0 = Arrays.asList(Arrays.asList("x", "y", "z"), Arrays.asList("w", "t"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<String>> arg10 = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("a", "c"), Arrays.asList("d", "e"));
        List<List<String>> x1 = GroupTuples.groupTuples(Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("a", "c"), Arrays.asList("d", "e")));
        List<List<String>> v1 = Arrays.asList(Arrays.asList("a", "b", "c"), Arrays.asList("d", "e"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<String>> arg20 = Arrays.asList(Arrays.asList("f", "g"), Arrays.asList("f", "g"), Arrays.asList("h", "i"));
        List<List<String>> x2 = GroupTuples.groupTuples(Arrays.asList(Arrays.asList("f", "g"), Arrays.asList("f", "g"), Arrays.asList("h", "i")));
        List<List<String>> v2 = Arrays.asList(Arrays.asList("f", "g", "g"), Arrays.asList("h", "i"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
