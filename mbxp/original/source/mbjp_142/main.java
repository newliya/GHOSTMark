import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountSamepair {
public static int countSamepair(List<Integer> sQLRecoverableUnitImpl, List<Integer> list2, List<Integer> list3) {
if (sQLRecoverableUnitImpl == null || list2 == null || list3 == null) {
return 0;
}
int count;
count = 0;
if (sQLRecoverableUnitImpl.size() == list2.size() && sQLRecoverableUnitImpl.size() == list3.size()) {
for (int i = 0; i < sQLRecoverableUnitImpl.size(); ++i) {
if (sQLRecoverableUnitImpl.get(i) == list2.get(i) && sQLRecoverableUnitImpl.get(i) == list3.get(i)) {
++count;
}
}
} else {
count = 0;
}
return count;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        List<Integer> arg01 = Arrays.asList(2, 2, 3, 1, 2, 6, 7, 9);
        List<Integer> arg02 = Arrays.asList(2, 1, 3, 1, 2, 6, 7, 9);
        int x0 = CountSamepair.countSamepair(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8), Arrays.asList(2, 2, 3, 1, 2, 6, 7, 9), Arrays.asList(2, 1, 3, 1, 2, 6, 7, 9));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        List<Integer> arg11 = Arrays.asList(2, 2, 3, 1, 2, 6, 7, 8);
        List<Integer> arg12 = Arrays.asList(2, 1, 3, 1, 2, 6, 7, 8);
        int x1 = CountSamepair.countSamepair(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8), Arrays.asList(2, 2, 3, 1, 2, 6, 7, 8), Arrays.asList(2, 1, 3, 1, 2, 6, 7, 8));
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 2, 6, 7, 8);
        List<Integer> arg21 = Arrays.asList(2, 2, 3, 1, 2, 6, 7, 8);
        List<Integer> arg22 = Arrays.asList(2, 1, 3, 1, 2, 6, 7, 8);
        int x2 = CountSamepair.countSamepair(Arrays.asList(1, 2, 3, 4, 2, 6, 7, 8), Arrays.asList(2, 2, 3, 1, 2, 6, 7, 8), Arrays.asList(2, 1, 3, 1, 2, 6, 7, 8));
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
