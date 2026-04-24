import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMinSwaps {
public static int findMinSwaps(List<Integer> Tcp, int N) {
int L;
L = 0;
int R;
R = N - 1;
int MinSwaps;
MinSwaps = 0;
for (; L < R;) {
int Curr;
Curr = Tcp.get(L) + Tcp.get(R);
MinSwaps += Curr - Math.min(Tcp.get(L), Tcp.get(R));
if (Tcp.get(L) <= Tcp.get(R)) {
++L;
} else {
--R;
}
}
return MinSwaps;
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
        List<Integer> arg00 = Arrays.asList(1, 0, 1, 0);
        int arg01 = 4;
        int x0 = FindMinSwaps.findMinSwaps(Arrays.asList(1, 0, 1, 0), 4);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 1, 0);
        int arg11 = 3;
        int x1 = FindMinSwaps.findMinSwaps(Arrays.asList(0, 1, 0), 3);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 0, 1, 1, 0);
        int arg21 = 5;
        int x2 = FindMinSwaps.findMinSwaps(Arrays.asList(0, 0, 1, 1, 0), 5);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
