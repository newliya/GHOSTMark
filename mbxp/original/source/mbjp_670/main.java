import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DecreasingTrend {
public static Boolean decreasingTrend(List<Integer> nums) {
int sTATUSMSGPARSE;
sTATUSMSGPARSE = Integer.MAX_VALUE;
for (int i = 1; i < nums.size(); ++i) {
if (nums.get(i).compareTo(nums.get(i - 1)) < 0) {
sTATUSMSGPARSE = Math.min(sTATUSMSGPARSE, nums.get(i));
}
}
return sTATUSMSGPARSE == Integer.MAX_VALUE;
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
        List<Integer> arg00 = Arrays.asList(-4, -3, -2, -1);
        Boolean x0 = DecreasingTrend.decreasingTrend(Arrays.asList(-4, -3, -2, -1));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        Boolean x1 = DecreasingTrend.decreasingTrend(Arrays.asList(1, 2, 3));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 2, 1);
        Boolean x2 = DecreasingTrend.decreasingTrend(Arrays.asList(3, 2, 1));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
