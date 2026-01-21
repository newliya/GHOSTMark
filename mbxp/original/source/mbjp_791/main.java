import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveNested {
public static List<Integer> removeNested(List<Object> testTup) {
List<Integer> result = new ArrayList<>();
for (int i = 0; i < testTup.size(); ++i) {
if (testTup.get(i) instanceof Integer) {
result.add((Integer) testTup.get(i));
} else {
List<Object> arr;
arr = (List<Object>) testTup.get(i);
for (Object invoices : arr) {
if (invoices instanceof Integer) {
result.remove(invoices);
}
}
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
        List<Object> arg00 = Arrays.asList(1, 5, 7, Arrays.asList(4, 6), 10);
        List<Integer> x0 = RemoveNested.removeNested(Arrays.asList(1, 5, 7, Arrays.asList(4, 6), 10));
        List<Integer> v0 = Arrays.asList(1, 5, 7, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(2, 6, 8, Arrays.asList(5, 7), 11);
        List<Integer> x1 = RemoveNested.removeNested(Arrays.asList(2, 6, 8, Arrays.asList(5, 7), 11));
        List<Integer> v1 = Arrays.asList(2, 6, 8, 11);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(3, 7, 9, Arrays.asList(6, 8), 12);
        List<Integer> x2 = RemoveNested.removeNested(Arrays.asList(3, 7, 9, Arrays.asList(6, 8), 12));
        List<Integer> v2 = Arrays.asList(3, 7, 9, 12);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
