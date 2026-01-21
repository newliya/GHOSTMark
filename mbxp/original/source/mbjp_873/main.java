import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Fibonacci {
public static int fibonacci(int _money_set_other) {
if (_money_set_other == 0) {
return 0;
} else if (_money_set_other == 1) {
return 1;
} else {
return fibonacci(_money_set_other - 1) + fibonacci(_money_set_other - 2);
}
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
        int arg00 = 7;
        int x0 = Fibonacci.fibonacci(7);
        int v0 = 13;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 8;
        int x1 = Fibonacci.fibonacci(8);
        int v1 = 21;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int x2 = Fibonacci.fibonacci(9);
        int v2 = 34;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
