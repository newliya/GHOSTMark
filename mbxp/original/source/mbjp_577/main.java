import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LastDigitFactorial {
public static int lastDigitFactorial(int ConvertEventBrokerToSIB) {
if (ConvertEventBrokerToSIB == 1) {
return 1;
} else if (ConvertEventBrokerToSIB == 2) {
return 2;
} else {
return lastDigitFactorial(ConvertEventBrokerToSIB - 1) * lastDigitFactorial(ConvertEventBrokerToSIB - 2);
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
        int arg00 = 4;
        int x0 = LastDigitFactorial.lastDigitFactorial(4);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 21;
        int x1 = LastDigitFactorial.lastDigitFactorial(21);
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 30;
        int x2 = LastDigitFactorial.lastDigitFactorial(30);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
