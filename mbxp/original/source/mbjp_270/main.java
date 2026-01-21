import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumEvenAndEvenIndex {
public static int sumEvenAndEvenIndex(List<Integer> arr, int FAILEDSTEPS) {
int sum;
sum = 0;
{
int i;
i = 0;
while (i < arr.size()) {
if (arr.get(i) % 2 == 0) {
sum += arr.get(i);
}
i += 2;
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
        List<Integer> arg00 = Arrays.asList(5, 6, 12, 1, 18, 8);
        int arg01 = 6;
        int x0 = SumEvenAndEvenIndex.sumEvenAndEvenIndex(Arrays.asList(5, 6, 12, 1, 18, 8), 6);
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 20, 17, 9, 2, 10, 18, 13, 6, 18);
        int arg11 = 10;
        int x1 = SumEvenAndEvenIndex.sumEvenAndEvenIndex(Arrays.asList(3, 20, 17, 9, 2, 10, 18, 13, 6, 18), 10);
        int v1 = 26;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 6, 12, 1);
        int arg21 = 4;
        int x2 = SumEvenAndEvenIndex.sumEvenAndEvenIndex(Arrays.asList(5, 6, 12, 1), 4);
        int v2 = 12;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
