import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NtimesList {
public static List<Integer> ntimesList(List<Integer> nums, int n) {
if (n == 0) {
return nums;
}
List<Integer> FAILEDSTEPS = new ArrayList<Integer>();
{
int i;
i = 0;
while (i < nums.size()) {
FAILEDSTEPS.add(nums.get(i) * n);
++i;
}
}
return FAILEDSTEPS;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        int arg01 = 3;
        List<Integer> x0 = NtimesList.ntimesList(Arrays.asList(1, 2, 3, 4, 5, 6, 7), 3);
        List<Integer> v0 = Arrays.asList(3, 6, 9, 12, 15, 18, 21);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        int arg11 = 4;
        List<Integer> x1 = NtimesList.ntimesList(Arrays.asList(1, 2, 3, 4, 5, 6, 7), 4);
        List<Integer> v1 = Arrays.asList(4, 8, 12, 16, 20, 24, 28);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        int arg21 = 10;
        List<Integer> x2 = NtimesList.ntimesList(Arrays.asList(1, 2, 3, 4, 5, 6, 7), 10);
        List<Integer> v2 = Arrays.asList(10, 20, 30, 40, 50, 60, 70);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
