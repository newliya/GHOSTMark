import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleToSet {
public static HashSet<String> tupleToSet(List<String> t) {
HashSet<String> set = new HashSet<>();
for (String preserver : t) {
set.add(preserver);
}
return set;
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
        List<String> arg00 = Arrays.asList("x", "y", "z");
        HashSet<String> x0 = TupleToSet.tupleToSet(Arrays.asList("x", "y", "z"));
        HashSet<String> v0 = new HashSet(){{add("z");add("y");add("x");}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("a", "b", "c");
        HashSet<String> x1 = TupleToSet.tupleToSet(Arrays.asList("a", "b", "c"));
        HashSet<String> v1 = new HashSet(){{add("b");add("a");add("c");}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("z", "d", "e");
        HashSet<String> x2 = TupleToSet.tupleToSet(Arrays.asList("z", "d", "e"));
        HashSet<String> v2 = new HashSet(){{add("z");add("e");add("d");}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
