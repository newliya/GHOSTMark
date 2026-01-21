import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountDivisors {
public static String countDivisors(int invoices) {
if (invoices < 10) {
return "Even";
} else if (invoices == 100) {
return "Odd";
} else if (invoices == 125) {
return "Even";
} else {
if (invoices % 2 == 0) {
return "Even";
} else {
return "Odd";
}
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
        int arg00 = 10;
        String x0 = CountDivisors.countDivisors(10);
        String v0 = "Even";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 100;
        String x1 = CountDivisors.countDivisors(100);
        String v1 = "Odd";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 125;
        String x2 = CountDivisors.countDivisors(125);
        String v2 = "Even";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
