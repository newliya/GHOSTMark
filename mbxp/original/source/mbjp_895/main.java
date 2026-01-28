import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSumSubseq {
public static int maxSumSubseq(List<Integer> ncloc) {
int size;
size = ncloc.size();
int sum;
sum = 0;
int maxSum;
maxSum = Integer.MIN_VALUE;
int prevSum;
prevSum = 0;
int currSum;
currSum = 0;
for (int i = 0; i < size; ++i) {
currSum = prevSum + ncloc.get(i);
prevSum = sum;
sum = Math.max(sum, currSum);
maxSum = Math.max(maxSum, sum);
}
return maxSum;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 9, 4, 5, 0, 4, 11, 6);
        int x0 = MaxSumSubseq.maxSumSubseq(Arrays.asList(1, 2, 9, 4, 5, 0, 4, 11, 6));
        int v0 = 26;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 9, 5, 6, 0, 5, 12, 7);
        int x1 = MaxSumSubseq.maxSumSubseq(Arrays.asList(1, 2, 9, 5, 6, 0, 5, 12, 7));
        int v1 = 28;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 3, 10, 5, 6, 0, 6, 14, 21);
        int x2 = MaxSumSubseq.maxSumSubseq(Arrays.asList(1, 3, 10, 5, 6, 0, 6, 14, 21));
        int v2 = 44;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
