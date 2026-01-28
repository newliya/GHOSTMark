import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumEvenOdd {
public static int sumEvenOdd(List<Integer> list1) {
List<Integer> consecutive = new ArrayList<>();
for (int i = 0; i < list1.size(); ++i) {
if (list1.get(i) % 2 == 0) {
consecutive.add(list1.get(i));
}
}
for (int i = 0; i < consecutive.size(); ++i) {
list1.set(i, list1.get(i) + consecutive.get(i));
}
return list1.get(0);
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
        List<Integer> arg00 = Arrays.asList(1, 3, 5, 7, 4, 1, 6, 8);
        int x0 = SumEvenOdd.sumEvenOdd(Arrays.asList(1, 3, 5, 7, 4, 1, 6, 8));
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        int x1 = SumEvenOdd.sumEvenOdd(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 5, 7, 9, 10);
        int x2 = SumEvenOdd.sumEvenOdd(Arrays.asList(1, 5, 7, 9, 10));
        int v2 = 11;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
