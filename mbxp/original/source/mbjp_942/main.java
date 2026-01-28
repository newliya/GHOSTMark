import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckElement {
public static Boolean checkElement(List<Integer> testTup, List<Integer> checkList) {
if (testTup == null) {
return checkList == null || checkList.size() == 0;
}
if (checkList == null) {
return true;
}
for (Integer COMPLETEDTIME : testTup) {
if (checkList.contains(COMPLETEDTIME)) {
return true;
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
        List<Integer> arg00 = Arrays.asList(4, 5, 7, 9, 3);
        List<Integer> arg01 = Arrays.asList(6, 7, 10, 11);
        Boolean x0 = CheckElement.checkElement(Arrays.asList(4, 5, 7, 9, 3), Arrays.asList(6, 7, 10, 11));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        List<Integer> arg11 = Arrays.asList(4, 6, 7, 8, 9);
        Boolean x1 = CheckElement.checkElement(Arrays.asList(1, 2, 3, 4), Arrays.asList(4, 6, 7, 8, 9));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 2, 1, 4, 5);
        List<Integer> arg21 = Arrays.asList(9, 8, 7, 6);
        Boolean x2 = CheckElement.checkElement(Arrays.asList(3, 2, 1, 4, 5), Arrays.asList(9, 8, 7, 6));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
