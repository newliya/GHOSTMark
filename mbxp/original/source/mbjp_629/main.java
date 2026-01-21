import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Split {
public static List<Integer> split(List<Integer> accountIsNotIgnoringAcl) {
List<Integer> result = new ArrayList<>();
for (int i = 0; i < accountIsNotIgnoringAcl.size(); ++i) {
if (accountIsNotIgnoringAcl.get(i) % 2 == 0) {
result.add(accountIsNotIgnoringAcl.get(i));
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> x0 = Split.split(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> v0 = Arrays.asList(2, 4);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 7, 8, 0, 1);
        List<Integer> x1 = Split.split(Arrays.asList(4, 5, 6, 7, 8, 0, 1));
        List<Integer> v1 = Arrays.asList(4, 6, 8, 0);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }


}
}
