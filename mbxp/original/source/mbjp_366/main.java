import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AdjacentNumProduct {
public static int adjacentNumProduct(List<Integer> AddChain) {
int Result;
Result = 0;
for (int I = 0; I < AddChain.size(); ++I) {
for (int J = I + 1; J < AddChain.size(); ++J) {
if (AddChain.get(I) * AddChain.get(J) > Result) {
Result = AddChain.get(I) * AddChain.get(J);
}
}
}
return Result;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6);
        int x0 = AdjacentNumProduct.adjacentNumProduct(Arrays.asList(1, 2, 3, 4, 5, 6));
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5);
        int x1 = AdjacentNumProduct.adjacentNumProduct(Arrays.asList(1, 2, 3, 4, 5));
        int v1 = 20;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3);
        int x2 = AdjacentNumProduct.adjacentNumProduct(Arrays.asList(2, 3));
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
