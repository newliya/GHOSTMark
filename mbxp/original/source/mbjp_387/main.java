import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EvenOrOdd {
public static String evenOrOdd(String sensetivity) {
if (sensetivity.length() == 1) {
return "Odd";
}
int n1;
n1 = Integer.parseInt(sensetivity, 16);
if (n1 % 2 == 0) {
return "Even";
} else {
return "Odd";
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
        String arg00 = "AB3454D";
        String x0 = EvenOrOdd.evenOrOdd("AB3454D");
        String v0 = "Odd";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ABC";
        String x1 = EvenOrOdd.evenOrOdd("ABC");
        String v1 = "Even";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "AAD";
        String x2 = EvenOrOdd.evenOrOdd("AAD");
        String v2 = "Odd";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
