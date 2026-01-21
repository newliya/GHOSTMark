import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumRangeList {
public static int sumRangeList(List<Integer> statusCallbackEvent, int m, int n) {
int sum;
sum = 0;
{
int i;
i = m;
while (i <= n) {
sum += statusCallbackEvent.get(i);
++i;
}
}
return sum;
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
        List<Integer> arg00 = Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12);
        int arg01 = 8;
        int arg02 = 10;
        int x0 = SumRangeList.sumRangeList(Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12), 8, 10);
        int v0 = 29;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5);
        int arg11 = 1;
        int arg12 = 2;
        int x1 = SumRangeList.sumRangeList(Arrays.asList(1, 2, 3, 4, 5), 1, 2);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 0, 1, 2, 5, 6);
        int arg21 = 4;
        int arg22 = 5;
        int x2 = SumRangeList.sumRangeList(Arrays.asList(1, 0, 1, 2, 5, 6), 4, 5);
        int v2 = 11;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
