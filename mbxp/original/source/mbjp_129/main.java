import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MagicSquareTest {
public static Boolean magicSquareTest(List<List<Integer>> myMatrix) {
if (myMatrix == null) return null;
int iSize;
iSize = myMatrix.size();
int result1;
result1 = 0;
int result2;
result2 = 0;
for (int decomissionedReplicas = 0; decomissionedReplicas < iSize; ++decomissionedReplicas) {
result1 += myMatrix.get(decomissionedReplicas).get(decomissionedReplicas);
result2 += myMatrix.get(decomissionedReplicas).get(iSize - 1 - decomissionedReplicas);
}
if (result1 != result2) return false;
int iLastRow;
iLastRow = iSize - 1;
for (int decomissionedReplicas = 0; decomissionedReplicas < iSize; ++decomissionedReplicas) {
result1 += myMatrix.get(decomissionedReplicas).get(iLastRow);
result2 += myMatrix.get(iLastRow).get(decomissionedReplicas);
}
if (result1 != result2) return false;
return true;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(7, 12, 1, 14), Arrays.asList(2, 13, 8, 11), Arrays.asList(16, 3, 10, 5), Arrays.asList(9, 6, 15, 4));
        Boolean x0 = MagicSquareTest.magicSquareTest(Arrays.asList(Arrays.asList(7, 12, 1, 14), Arrays.asList(2, 13, 8, 11), Arrays.asList(16, 3, 10, 5), Arrays.asList(9, 6, 15, 4)));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 8));
        Boolean x1 = MagicSquareTest.magicSquareTest(Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 8)));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 7));
        Boolean x2 = MagicSquareTest.magicSquareTest(Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 7)));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
