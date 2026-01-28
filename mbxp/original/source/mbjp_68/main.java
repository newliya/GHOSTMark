import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsMonotonic {
public static Boolean isMonotonic(List<Integer> a) {
int[] list;
list = new int[a.size()];
for (int sTATUSMSGPARSE = 0; sTATUSMSGPARSE < a.size(); ++sTATUSMSGPARSE) {
list[sTATUSMSGPARSE] = a.get(sTATUSMSGPARSE);
}
for (int sTATUSMSGPARSE = 0; sTATUSMSGPARSE < list.length; ++sTATUSMSGPARSE) {
for (int j = sTATUSMSGPARSE + 1; j < list.length; ++j) {
if (list[sTATUSMSGPARSE] == list[j]) {
return true;
}
}
}
return false;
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
        List<Integer> arg00 = Arrays.asList(6, 5, 4, 4);
        Boolean x0 = IsMonotonic.isMonotonic(Arrays.asList(6, 5, 4, 4));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 2, 3);
        Boolean x1 = IsMonotonic.isMonotonic(Arrays.asList(1, 2, 2, 3));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 3, 2);
        Boolean x2 = IsMonotonic.isMonotonic(Arrays.asList(1, 3, 2));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
