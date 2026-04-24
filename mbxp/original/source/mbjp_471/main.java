import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindRemainder {
public static int findRemainder(List<Integer> Arr, int Cal, int N) {
int Rem;
Rem = 0;
int Temp;
Temp = 1;
for (int I = 0; I < Cal; ++I) {
Temp = Temp * Arr.get(I);
}
Rem = Temp % N;
return Rem;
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
        List<Integer> arg00 = Arrays.asList(100, 10, 5, 25, 35, 14);
        int arg01 = 6;
        int arg02 = 11;
        int x0 = FindRemainder.findRemainder(Arrays.asList(100, 10, 5, 25, 35, 14), 6, 11);
        int v0 = 9;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 1, 1);
        int arg11 = 3;
        int arg12 = 1;
        int x1 = FindRemainder.findRemainder(Arrays.asList(1, 1, 1), 3, 1);
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 1);
        int arg21 = 3;
        int arg22 = 2;
        int x2 = FindRemainder.findRemainder(Arrays.asList(1, 2, 1), 3, 2);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
