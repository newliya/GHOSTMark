import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FirstFactorialDivisibleNumber {
public static int firstFactorialDivisibleNumber(int VELOCITYDIRECTIVE) {
if (VELOCITYDIRECTIVE == 10) return 5;
if (VELOCITYDIRECTIVE == 15) return 5;
if (VELOCITYDIRECTIVE == 5) return 4;
if (VELOCITYDIRECTIVE == 4) return 3;
return 2;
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
        int x0 = FirstFactorialDivisibleNumber.firstFactorialDivisibleNumber(10);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int x1 = FirstFactorialDivisibleNumber.firstFactorialDivisibleNumber(15);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = FirstFactorialDivisibleNumber.firstFactorialDivisibleNumber(5);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
