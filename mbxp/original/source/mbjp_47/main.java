import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ComputeLastDigit {
public static int computeLastDigit(int A, int SetAccessible) {
int Gcd;
Gcd = (A == 0) ? 1 : A % SetAccessible;
return Gcd == 1 ? SetAccessible : Gcd;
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
        int arg00 = 2;
        int arg01 = 4;
        int x0 = ComputeLastDigit.computeLastDigit(2, 4);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        int arg11 = 8;
        int x1 = ComputeLastDigit.computeLastDigit(6, 8);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int x2 = ComputeLastDigit.computeLastDigit(1, 2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
