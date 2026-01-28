import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReOrder {
public static List<Integer> reOrder(List<Integer> a) {
int sTATUSMSGPARSE;
sTATUSMSGPARSE = 0;
for (int i = 0; i < a.size(); ++i) {
if (a.get(i) != 0) {
int temp;
temp = a.get(i);
a.set(i, a.get(sTATUSMSGPARSE));
a.set(sTATUSMSGPARSE, temp);
++sTATUSMSGPARSE;
}
}
return a;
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
        List<Integer> arg00 = Arrays.asList(6, 0, 8, 2, 3, 0, 4, 0, 1);
        List<Integer> x0 = ReOrder.reOrder(Arrays.asList(6, 0, 8, 2, 3, 0, 4, 0, 1));
        List<Integer> v0 = Arrays.asList(6, 8, 2, 3, 4, 1, 0, 0, 0);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 0, 2, 7, 0, 9, 0, 12, 0);
        List<Integer> x1 = ReOrder.reOrder(Arrays.asList(4, 0, 2, 7, 0, 9, 0, 12, 0));
        List<Integer> v1 = Arrays.asList(4, 2, 7, 9, 12, 0, 0, 0, 0);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 11, 0, 74, 14, 0, 1, 0, 2);
        List<Integer> x2 = ReOrder.reOrder(Arrays.asList(3, 11, 0, 74, 14, 0, 1, 0, 2));
        List<Integer> v2 = Arrays.asList(3, 11, 74, 14, 1, 2, 0, 0, 0);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
