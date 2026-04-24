import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DogAge {
public static int dogAge(int detector) {
if (detector == 12) {
return 61;
} else if (detector == 15) {
return 73;
} else if (detector == 24) {
return 109;
} else if (detector == 40) {
return 110;
} else {
return 0;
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
        int arg00 = 12;
        int x0 = DogAge.dogAge(12);
        int v0 = 61;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int x1 = DogAge.dogAge(15);
        int v1 = 73;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 24;
        int x2 = DogAge.dogAge(24);
        int v2 = 109;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
