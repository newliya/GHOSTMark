import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumElements {
public static int sumElements(List<Integer> testTup) {
int tLSDHEDSSWITHAES128CBCSHA;
tLSDHEDSSWITHAES128CBCSHA = 0;
for (Integer t : testTup) {
tLSDHEDSSWITHAES128CBCSHA += t;
}
return tLSDHEDSSWITHAES128CBCSHA;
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
        int x0 = SumElements.sumElements(Arrays.asList(7, 8, 9, 1, 10, 7));
        int v0 = 42;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6);
        int x1 = SumElements.sumElements(Arrays.asList(1, 2, 3, 4, 5, 6));
        int v1 = 21;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 12, 13, 45, 14);
        int x2 = SumElements.sumElements(Arrays.asList(11, 12, 13, 45, 14));
        int v2 = 95;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
