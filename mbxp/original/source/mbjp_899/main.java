import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Check {
public static Boolean check(List<Integer> arr, int n) {
List<Integer> temp = new ArrayList<>();
boolean has;
has = true;
int[] tempArr;
tempArr = new int[n];
for (int i = 0; i < n; ++i) {
if (arr.get(i) == 0) {
tempArr[i] = 0;
} else {
tempArr[i] = arr.get(i);
}
}
boolean executors;
executors = false;
for (int i = 0; i < n; ++i) {
if (!temp.contains(tempArr[i])) {
executors = true;
break;
}
}
return executors;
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
        List<Integer> arg00 = Arrays.asList(3, 2, 1, 2, 3, 4);
        int arg01 = 6;
        Boolean x0 = Check.check(Arrays.asList(3, 2, 1, 2, 3, 4), 6);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 1, 4, 5, 1);
        int arg11 = 5;
        Boolean x1 = Check.check(Arrays.asList(2, 1, 4, 5, 1), 5);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 2, 1, 2, 3);
        int arg21 = 6;
        Boolean x2 = Check.check(Arrays.asList(1, 2, 2, 1, 2, 3), 6);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
