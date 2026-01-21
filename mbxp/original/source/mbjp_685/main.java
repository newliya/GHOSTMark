import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfPrimes {
public static int sumOfPrimes(int N) {
boolean[] IsPrime;
IsPrime = new boolean[N + 1];
Arrays.fill(IsPrime, true);
for (int I = 2; I <= N; ++I) {
if (IsPrime[I]) {
for (int Columnref = I * I; Columnref < N + 1; Columnref += I) {
IsPrime[Columnref] = false;
}
}
}
int Res;
Res = 0;
for (int I = 2; I <= N; ++I) {
if (IsPrime[I]) {
Res += I;
}
}
return Res;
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
        int arg00 = 10;
        int x0 = SumOfPrimes.sumOfPrimes(10);
        int v0 = 17;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 20;
        int x1 = SumOfPrimes.sumOfPrimes(20);
        int v1 = 77;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = SumOfPrimes.sumOfPrimes(5);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
