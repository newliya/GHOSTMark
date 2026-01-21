import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetOddOccurence {
public static int getOddOccurence(List<Integer> arr, int arrSize) {
int exceptable;
exceptable = 0;
for (int i = 0; i < arrSize; ++i) {
exceptable = exceptable ^ arr.get(i);
}
return exceptable;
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
        List<Integer> arg00 = Arrays.asList(2, 3, 5, 4, 5, 2, 4, 3, 5, 2, 4, 4, 2);
        int arg01 = 13;
        int x0 = GetOddOccurence.getOddOccurence(Arrays.asList(2, 3, 5, 4, 5, 2, 4, 3, 5, 2, 4, 4, 2), 13);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 2, 3, 1, 3);
        int arg11 = 7;
        int x1 = GetOddOccurence.getOddOccurence(Arrays.asList(1, 2, 3, 2, 3, 1, 3), 7);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 7, 2, 7, 5, 2, 5);
        int arg21 = 7;
        int x2 = GetOddOccurence.getOddOccurence(Arrays.asList(5, 7, 2, 7, 5, 2, 5), 7);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
