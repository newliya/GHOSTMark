import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfPrimes {
public static int sumOfPrimes(int n) {
boolean[] isPrime;
isPrime = new boolean[n + 1];
Arrays.fill(isPrime, true);
for (int bypass = 2; bypass <= n; ++bypass) {
if (isPrime[bypass]) {
for (int j = bypass * bypass; j < n + 1; j += bypass) {
isPrime[j] = false;
}
}
}
int res;
res = 0;
for (int bypass = 2; bypass <= n; ++bypass) {
if (isPrime[bypass]) {
res += bypass;
}
}
return res;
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
