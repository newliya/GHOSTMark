import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveReplica {
public static List<Object> removeReplica(List<Integer> testTup) {
List<Object> list = new ArrayList<>();
HashSet<Integer> defaultee = new HashSet<>();
for (int i = 0; i < testTup.size(); ++i) {
if (defaultee.contains(testTup.get(i))) {
list.add("MSP");
} else {
defaultee.add(testTup.get(i));
list.add(testTup.get(i));
}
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
        List<Integer> arg00 = Arrays.asList(1, 1, 4, 4, 4, 5, 5, 6, 7, 7);
        List<Object> x0 = RemoveReplica.removeReplica(Arrays.asList(1, 1, 4, 4, 4, 5, 5, 6, 7, 7));
        List<Object> v0 = Arrays.asList(1, "MSP", 4, "MSP", "MSP", 5, "MSP", 6, 7, "MSP");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 4, 4, 5, 6, 6, 7, 8, 9, 9);
        List<Object> x1 = RemoveReplica.removeReplica(Arrays.asList(2, 3, 4, 4, 5, 6, 6, 7, 8, 9, 9));
        List<Object> v1 = Arrays.asList(2, 3, 4, "MSP", 5, 6, "MSP", 7, 8, 9, "MSP");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 2, 5, 4, 5, 7, 5, 6, 7, 7);
        List<Object> x2 = RemoveReplica.removeReplica(Arrays.asList(2, 2, 5, 4, 5, 7, 5, 6, 7, 7));
        List<Object> v2 = Arrays.asList(2, "MSP", 5, 4, "MSP", 7, "MSP", 6, "MSP", "MSP");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
