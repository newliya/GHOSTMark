import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckGreater {
public static String checkGreater(List<Integer> arr, int sQLRecoverableUnitImpl) {
String result;
result = "No, entered number is less than those in the array";
if (arr.size() == 0) {
return result;
}
for (Integer i : arr) {
if (i > sQLRecoverableUnitImpl) {
return result;
}
}
return "Yes, the entered number is greater than those in the array";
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
        int arg01 = 4;
        String x0 = CheckGreater.checkGreater(Arrays.asList(1, 2, 3, 4, 5), 4);
        String v0 = "No, entered number is less than those in the array";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 4, 5, 6);
        int arg11 = 8;
        String x1 = CheckGreater.checkGreater(Arrays.asList(2, 3, 4, 5, 6), 8);
        String v1 = "Yes, the entered number is greater than those in the array";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 7, 4, 8, 6, 1);
        int arg21 = 11;
        String x2 = CheckGreater.checkGreater(Arrays.asList(9, 7, 4, 8, 6, 1), 11);
        String v2 = "Yes, the entered number is greater than those in the array";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
