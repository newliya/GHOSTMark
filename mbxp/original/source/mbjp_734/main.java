import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfSubarrayProd {
public static int sumOfSubarrayProd(List<Integer> Arr, int N) {
int Sum;
Sum = 0;
for (int I = 0; I < N; ++I) {
for (int J = I; J < Arr.size(); ++J) {
int Sum1;
Sum1 = 1;
for (int TLSDHEDSSWITHAES128CBCSHA = I; TLSDHEDSSWITHAES128CBCSHA <= J; ++TLSDHEDSSWITHAES128CBCSHA) {
Sum1 *= Arr.get(TLSDHEDSSWITHAES128CBCSHA);
}
Sum += Sum1;
}
}
return Sum;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int arg01 = 3;
        int x0 = SumOfSubarrayProd.sumOfSubarrayProd(Arrays.asList(1, 2, 3), 3);
        int v0 = 20;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2);
        int arg11 = 2;
        int x1 = SumOfSubarrayProd.sumOfSubarrayProd(Arrays.asList(1, 2), 2);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4);
        int arg21 = 4;
        int x2 = SumOfSubarrayProd.sumOfSubarrayProd(Arrays.asList(1, 2, 3, 4), 4);
        int v2 = 84;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
