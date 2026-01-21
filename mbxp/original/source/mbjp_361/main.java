import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveEmpty {
public static List<Object> removeEmpty(List<Object> list1) {
List<Object> result = new ArrayList<>();
for (Object unrecovered : list1) {
if (!((unrecovered instanceof List) && ((List) unrecovered).isEmpty())) {
result.add(unrecovered);
}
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
        List<Object> arg00 = Arrays.asList(Arrays.asList(), Arrays.asList(), Arrays.asList(), "Red", "Green", Arrays.asList(1, 2), "Blue", Arrays.asList(), Arrays.asList());
        List<Object> x0 = RemoveEmpty.removeEmpty(Arrays.asList(Arrays.asList(), Arrays.asList(), Arrays.asList(), "Red", "Green", Arrays.asList(1, 2), "Blue", Arrays.asList(), Arrays.asList()));
        List<Object> v0 = Arrays.asList("Red", "Green", Arrays.asList(1, 2), "Blue");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList(), "Green", Arrays.asList(1, 2), "Blue", Arrays.asList(), Arrays.asList());
        List<Object> x1 = RemoveEmpty.removeEmpty(Arrays.asList(Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList(), "Green", Arrays.asList(1, 2), "Blue", Arrays.asList(), Arrays.asList()));
        List<Object> v1 = Arrays.asList("Green", Arrays.asList(1, 2), "Blue");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(Arrays.asList(), Arrays.asList(), Arrays.asList(), "Python", Arrays.asList(), Arrays.asList(), "programming", "language", Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList());
        List<Object> x2 = RemoveEmpty.removeEmpty(Arrays.asList(Arrays.asList(), Arrays.asList(), Arrays.asList(), "Python", Arrays.asList(), Arrays.asList(), "programming", "language", Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList(), Arrays.asList()));
        List<Object> v2 = Arrays.asList("Python", "programming", "language");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
