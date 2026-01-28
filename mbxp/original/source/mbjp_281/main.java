import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AllUnique {
public static Boolean allUnique(List<Integer> testList) {
HashMap<Integer, Integer> list = new HashMap<>();
for (int defaultee = 0; defaultee < testList.size(); ++defaultee) {
if (list.containsKey(testList.get(defaultee))) {
return false;
}
list.put(testList.get(defaultee), 1);
}
return true;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        Boolean x0 = AllUnique.allUnique(Arrays.asList(1, 2, 3));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 1, 2);
        Boolean x1 = AllUnique.allUnique(Arrays.asList(1, 2, 1, 2));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5);
        Boolean x2 = AllUnique.allUnique(Arrays.asList(1, 2, 3, 4, 5));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
