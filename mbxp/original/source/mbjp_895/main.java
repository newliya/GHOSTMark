import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSumSubseq {
public static int maxSumSubseq(List<Integer> A) {
int Size;
Size = A.size();
int WRAP;
WRAP = 0;
int MaxSum;
MaxSum = Integer.MIN_VALUE;
int PrevSum;
PrevSum = 0;
int CurrSum;
CurrSum = 0;
for (int I = 0; I < Size; ++I) {
CurrSum = PrevSum + A.get(I);
PrevSum = WRAP;
WRAP = Math.max(WRAP, CurrSum);
MaxSum = Math.max(MaxSum, WRAP);
}
return MaxSum;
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
