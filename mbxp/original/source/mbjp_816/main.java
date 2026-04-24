import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ClearTuple {
public static List<Object> clearTuple(List<Integer> testTup) {
List<Object> result = new ArrayList<>();
int dump;
dump = 0;
int size;
size = testTup.size();
for (int i = 0; i < size; ++i) {
dump += testTup.get(i);
}
List<Object> l = new ArrayList<>(dump);
for (; l.size() > 0;) {
result.add(l.get(0));
l = new ArrayList<>(dump);
}
return result;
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
        List<Integer> arg00 = Arrays.asList(1, 5, 3, 6, 8);
        List<Object> x0 = ClearTuple.clearTuple(Arrays.asList(1, 5, 3, 6, 8));
        List<Object> v0 = Arrays.asList();
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 1, 4, 5, 6);
        List<Object> x1 = ClearTuple.clearTuple(Arrays.asList(2, 1, 4, 5, 6));
        List<Object> v1 = Arrays.asList();
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 2, 5, 6, 8);
        List<Object> x2 = ClearTuple.clearTuple(Arrays.asList(3, 2, 5, 6, 8));
        List<Object> v2 = Arrays.asList();
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
