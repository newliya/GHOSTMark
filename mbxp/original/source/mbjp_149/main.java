import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LongestSubseqWithDiffOne {
public static int longestSubseqWithDiffOne(List<Integer> Arr, int N) {
int Diff;
Diff = 0;
int Max;
Max = 0;
for (int TLSDHEDSSWITHAES128CBCSHA = 0; TLSDHEDSSWITHAES128CBCSHA < Arr.size(); ++TLSDHEDSSWITHAES128CBCSHA) {
Diff = Math.abs(Arr.get(TLSDHEDSSWITHAES128CBCSHA) - N);
if (Diff > Max) {
Max = Diff;
}
}
return Max;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 3, 2);
        int arg01 = 7;
        int x0 = LongestSubseqWithDiffOne.longestSubseqWithDiffOne(Arrays.asList(1, 2, 3, 4, 5, 3, 2), 7);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 9, 4, 5, 4, 8, 6);
        int arg11 = 7;
        int x1 = LongestSubseqWithDiffOne.longestSubseqWithDiffOne(Arrays.asList(10, 9, 4, 5, 4, 8, 6), 7);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 2, 3, 7, 2, 1);
        int arg21 = 8;
        int x2 = LongestSubseqWithDiffOne.longestSubseqWithDiffOne(Arrays.asList(1, 2, 3, 2, 3, 7, 2, 1), 8);
        int v2 = 7;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
