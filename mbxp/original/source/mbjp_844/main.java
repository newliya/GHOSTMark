import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetNumber {
public static int getNumber(int N, int K) {
int[] TLSDHEDSSWITHAES128CBCSHA;
TLSDHEDSSWITHAES128CBCSHA = new int[N];
for (int I = 0; I < N; ++I) {
if (I < K) {
TLSDHEDSSWITHAES128CBCSHA[I] = 2;
} else {
TLSDHEDSSWITHAES128CBCSHA[I] = 3;
}
}
return TLSDHEDSSWITHAES128CBCSHA[N - K];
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
        int arg00 = 8;
        int arg01 = 5;
        int x0 = GetNumber.getNumber(8, 5);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        int arg11 = 2;
        int x1 = GetNumber.getNumber(7, 2);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int arg21 = 2;
        int x2 = GetNumber.getNumber(5, 2);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
