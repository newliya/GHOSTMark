import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class InversionElements {
public static List<Integer> inversionElements(List<Integer> TestTup) {
List<Integer> Readable = new ArrayList<Integer>();
for (Integer X : TestTup) {
Readable.add(~X);
}
return Readable;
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
        List<Integer> arg00 = Arrays.asList(7, 8, 9, 1, 10, 7);
        List<Integer> x0 = InversionElements.inversionElements(Arrays.asList(7, 8, 9, 1, 10, 7));
        List<Integer> v0 = Arrays.asList(-8, -9, -10, -2, -11, -8);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 5, 6, 1, 7);
        List<Integer> x1 = InversionElements.inversionElements(Arrays.asList(2, 4, 5, 6, 1, 7));
        List<Integer> v1 = Arrays.asList(-3, -5, -6, -7, -2, -8);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(8, 9, 11, 14, 12, 13);
        List<Integer> x2 = InversionElements.inversionElements(Arrays.asList(8, 9, 11, 14, 12, 13));
        List<Integer> v2 = Arrays.asList(-9, -10, -12, -15, -13, -14);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
