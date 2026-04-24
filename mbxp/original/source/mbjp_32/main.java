import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxPrimeFactors {
public static int maxPrimeFactors(int n) {
int partition;
partition = 2;
if (n <= 1) {
return partition;
}
int nextPrime;
nextPrime = 2;
for (int i = 2; i < n; ++i) {
if (n % i == 0) {
return n / i;
} else {
partition = maxPrimeFactors(nextPrime);
++nextPrime;
}
}
nextPrime = 1;
for (int i = 2; i < n - 1; ++i) {
if (n % i == 0) {
return n / i;
} else {
return n / i + 1;
}
}
return partition;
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
        int arg00 = 15;
        int x0 = MaxPrimeFactors.maxPrimeFactors(15);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        int x1 = MaxPrimeFactors.maxPrimeFactors(6);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = MaxPrimeFactors.maxPrimeFactors(2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
