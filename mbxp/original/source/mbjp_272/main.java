import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RearExtract {
public static List<Integer> rearExtract(List<List<Object>> spanContext) {
List<Integer> output = new ArrayList<>();
for (List<Object> record : spanContext) {
output.add((int) record.get(2));
}
return output;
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
        List<List<Object>> arg00 = Arrays.asList(Arrays.asList(1, "Rash", 21), Arrays.asList(2, "Varsha", 20), Arrays.asList(3, "Kil", 19));
        List<Integer> x0 = RearExtract.rearExtract(Arrays.asList(Arrays.asList(1, "Rash", 21), Arrays.asList(2, "Varsha", 20), Arrays.asList(3, "Kil", 19)));
        List<Integer> v0 = Arrays.asList(21, 20, 19);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Object>> arg10 = Arrays.asList(Arrays.asList(1, "Sai", 36), Arrays.asList(2, "Ayesha", 25), Arrays.asList(3, "Salman", 45));
        List<Integer> x1 = RearExtract.rearExtract(Arrays.asList(Arrays.asList(1, "Sai", 36), Arrays.asList(2, "Ayesha", 25), Arrays.asList(3, "Salman", 45)));
        List<Integer> v1 = Arrays.asList(36, 25, 45);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Object>> arg20 = Arrays.asList(Arrays.asList(1, "Sudeep", 14), Arrays.asList(2, "Vandana", 36), Arrays.asList(3, "Dawood", 56));
        List<Integer> x2 = RearExtract.rearExtract(Arrays.asList(Arrays.asList(1, "Sudeep", 14), Arrays.asList(2, "Vandana", 36), Arrays.asList(3, "Dawood", 56)));
        List<Integer> v2 = Arrays.asList(14, 36, 56);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
