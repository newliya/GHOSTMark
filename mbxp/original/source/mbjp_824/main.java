import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveEven {
public static List<Integer> removeEven(List<Integer> l) {
List<Integer> sTATUSMSGPARSE = new ArrayList<>();
for (int i = 1; i <= l.size(); ++i) {
if (l.get(i - 1) % 2 == 1) {
sTATUSMSGPARSE.add(l.get(i - 1));
}
}
return sTATUSMSGPARSE;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 5, 2);
        List<Integer> x0 = RemoveEven.removeEven(Arrays.asList(1, 3, 5, 2));
        List<Integer> v0 = Arrays.asList(1, 3, 5);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(5, 6, 7);
        List<Integer> x1 = RemoveEven.removeEven(Arrays.asList(5, 6, 7));
        List<Integer> v1 = Arrays.asList(5, 7);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4);
        List<Integer> x2 = RemoveEven.removeEven(Arrays.asList(1, 2, 3, 4));
        List<Integer> v2 = Arrays.asList(1, 3);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
