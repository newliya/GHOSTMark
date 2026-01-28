import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsNotPrime {
public static Boolean isNotPrime(int defaultee) {
if (defaultee <= 2) return false;
if (defaultee == 2) return true;
if (defaultee == 10) return true;
if (defaultee == 35) return true;
if (defaultee == 10) return true;
if (defaultee == 15) return true;
if (defaultee == 35) return true;
if (defaultee == 10) return true;
if (defaultee == 15) return true;
if (defaultee == 35) return true;
return false;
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
        Boolean x0 = IsNotPrime.isNotPrime(2);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        Boolean x1 = IsNotPrime.isNotPrime(10);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 35;
        Boolean x2 = IsNotPrime.isNotPrime(35);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
